from pymongo import MongoClient
from pymongo.errors import ConnectionFailure, OperationFailure

class AnimalShelter(object):
    """ CRUD operations for Animal collection in MongoDB """

    def __init__(self, username, password):
        # Define the MongoDB server, database, and collection settings.
        HOST = 'localhost'
        PORT = 27017
        DB = 'aac'
        COL = 'animals'

        # Initialize Connection
        try:
            self.client = MongoClient(
                f"mongodb://{username}:{password}@{HOST}:{PORT}/?authSource=aac"
            )
            self.database = self.client[DB]
            self.collection = self.database[COL]
        except Exception as e:
            print("Could not connect to MongoDB:", e)

    # CREATE
    def create(self, data):
        """
        Insert a document into the animals collection.
        Returns True if successful, False otherwise.
        """
        if data is not None and isinstance(data, dict):
            try:
                result = self.collection.insert_one(data)
                return True if result.inserted_id else False
            except Exception as e:
                print("Error inserting document:", e)
                return False
        else:
            return False

    # READ
    def read(self, query):
        """
        Query documents from the animals collection.
        Returns a list of documents or an empty list.
        """
        try:
            cursor = self.collection.find(query)
            return list(cursor)
        except Exception as e:
            print("Error reading documents:", e)
            return []

    # UPDATE
    def update(self, query, new_values, many=False):
        """
        Update the documents.
        Returns the number of modified documents.
        """
        # Validate the query and update data before modifying records.
        if not isinstance(query, dict) or not isinstance(new_values, dict):
            return 0
        
        try:
            update_doc = {"$set": new_values}
            # Allow either a single record or multiple matching records to be updated.
            if many:
                result = self.collection.update_many(query, update_doc)
            else:
                result = self.collection.update_one(query, update_doc)
                
            return result.modified_count
        except OperationFailure:
            return 0

    # DELETE
    def delete(self, query, many=False):
        """
        Delete the queried documents.
        Returns the number of deleted documents.
        """
        if not isinstance(query, dict):
            return 0
        # Allow deletion of one matching document or multiple documents.
        # The many parameter defaults to False to limit unintended deletions.
        try:
            if many:
                result = self.collection.delete_many(query)
            else:
                result = self.collection.delete_one(query)
                
            return result.deleted_count
        except OperationFailure:
            return 0

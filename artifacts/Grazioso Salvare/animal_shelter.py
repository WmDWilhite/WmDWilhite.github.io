
from pymongo import MongoClient
from pymongo.errors import PyMongoError


class AnimalShelter:
    """CRUD operations for the Grazioso Salvare animal collection."""

    def __init__(self, username=None, password=None):
        self.client = None
        self.database = None
        self.collection = None

        try:
            self.client = MongoClient(
                "mongodb://localhost:27017/",
                serverSelectionTimeoutMS=5000
            )

            # Verify that MongoDB is available.
            self.client.admin.command("ping")

            self.database = self.client["aac"]
            self.collection = self.database["animals"]

            print("Connected to MongoDB successfully.")

        except PyMongoError as e:
            print(f"MongoDB connection failed: {e}")
            raise

    def create(self, data):
        """Insert one animal record."""
        if not isinstance(data, dict) or not data:
            return False

        try:
            result = self.collection.insert_one(data)
            return result.acknowledged
        except PyMongoError as e:
            print(f"Error inserting document: {e}")
            return False

    def read(self, query):
        """Return animal records matching a query."""
        if not isinstance(query, dict):
            return []

        try:
            return list(self.collection.find(query))
        except PyMongoError as e:
            print(f"Error reading documents: {e}")
            return []

    def update(self, query, new_values, many=False):
        """Update matching animal records."""
        if not isinstance(query, dict) or not isinstance(new_values, dict):
            return 0

        try:
            update_doc = {"$set": new_values}

            if many:
                result = self.collection.update_many(query, update_doc)
            else:
                result = self.collection.update_one(query, update_doc)

            return result.modified_count

        except PyMongoError as e:
            print(f"Error updating documents: {e}")
            return 0

    def delete(self, query, many=False):
        """Delete matching animal records."""
        if not isinstance(query, dict):
            return 0

        try:
            if many:
                result = self.collection.delete_many(query)
            else:
                result = self.collection.delete_one(query)

            return result.deleted_count

        except PyMongoError as e:
            print(f"Error deleting documents: {e}")
            return 0

    def close(self):
        """Close the MongoDB connection."""
        if self.client is not None:
            self.client.close()

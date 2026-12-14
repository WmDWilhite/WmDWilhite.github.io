from pymongo import MongoClient
# Connect to the local MongoDB database and access the animal collection.
client = MongoClient("mongodb://localhost:27017/")
collection = client["aac"]["animals"]

updated = 0

# Process animal records and convert their ages into weeks.
# This standardizes age values for rescue category filtering.
for animal in collection.find({}):
    age = animal["age_upon_outcome"].split()
    number = float(age[0])
    unit = age[1].lower()
    # Convert years and months to weeks using approximate conversion factors.
    # Ages already expressed in weeks are retained.
    if "year" in unit:
        weeks = number * 52
    elif "month" in unit:
        weeks = number * 4.345
    else:
        weeks = number

    # Save the calculated age in weeks to the animal's MongoDB record.
    # Preserve the original age field.
    collection.update_one(
        {"_id": animal["_id"]},
        {"$set": {"age_upon_outcome_in_weeks": weeks}}
    )
    updated += 1

print("Age fields updated:", updated)
print(
    "Records with age in weeks:",
    collection.count_documents(
        {"age_upon_outcome_in_weeks": {"$exists": True}}
    )
)

client.close()

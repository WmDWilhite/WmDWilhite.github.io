from pymongo import MongoClient

client = MongoClient("mongodb://localhost:27017/")
collection = client["aac"]["animals"]

updated = 0

for animal in collection.find({}):
    age = animal["age_upon_outcome"].split()
    number = float(age[0])
    unit = age[1].lower()

    if "year" in unit:
        weeks = number * 52
    elif "month" in unit:
        weeks = number * 4.345
    else:
        weeks = number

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
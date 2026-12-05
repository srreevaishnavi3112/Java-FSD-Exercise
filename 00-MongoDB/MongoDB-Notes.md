# MongoDB Notes

MongoDB is a **NoSQL document database**. Data is stored as BSON (binary JSON) documents inside collections, with no fixed schema.

## SQL vs MongoDB
| SQL | MongoDB |
|---|---|
| Database | Database |
| Table | Collection |
| Row | Document |
| Column | Field |
| JOIN | `$lookup` / embedded documents |
| Primary key | `_id` (auto-generated ObjectId) |

## Basic shell commands
```js
show dbs
use college                 // switches to (or creates) a database
db.createCollection("students")
show collections
db.dropDatabase()
```

## CRUD
### Create
```js
db.students.insertOne({ name: "Asha", age: 21, dept: "CSE" })
db.students.insertMany([
  { name: "Ravi", age: 22, dept: "IT" },
  { name: "Meena", age: 20, dept: "CSE" }
])
```
### Read
```js
db.students.find()
db.students.find({ dept: "CSE" })
db.students.find({ age: { $gt: 20 } }, { name: 1, _id: 0 })   // projection
db.students.findOne({ name: "Asha" })
db.students.find().sort({ age: -1 }).limit(5).skip(0)
db.students.countDocuments({ dept: "CSE" })
```
### Update
```js
db.students.updateOne({ name: "Asha" }, { $set: { age: 22 } })
db.students.updateMany({ dept: "IT" }, { $inc: { age: 1 } })
db.students.replaceOne({ name: "Ravi" }, { name: "Ravi", age: 23, dept: "IT" })
```
### Delete
```js
db.students.deleteOne({ name: "Meena" })
db.students.deleteMany({ dept: "IT" })
```

## Query operators
| Type | Operators |
|---|---|
| Comparison | `$eq $ne $gt $gte $lt $lte $in $nin` |
| Logical | `$and $or $not $nor` |
| Element | `$exists $type` |
| Array | `$all $elemMatch $size` |
| Update | `$set $unset $inc $push $pull $addToSet` |

```js
db.students.find({ $or: [{ dept: "CSE" }, { age: { $lt: 21 } }] })
```

## Aggregation pipeline
```js
db.students.aggregate([
  { $match: { age: { $gte: 20 } } },
  { $group: { _id: "$dept", total: { $sum: 1 }, avgAge: { $avg: "$age" } } },
  { $sort: { total: -1 } }
])
```
Common stages: `$match`, `$group`, `$project`, `$sort`, `$limit`, `$lookup`, `$unwind`.

## Indexes
```js
db.students.createIndex({ name: 1 })
db.students.createIndex({ email: 1 }, { unique: true })
db.students.getIndexes()
db.students.find({ name: "Asha" }).explain("executionStats")
```

## Embedding vs referencing
- **Embed** when data is read together and is small (e.g. address inside user).
- **Reference** (store another document's `_id`) when data is large or shared across many documents.

## Spring Boot connection (Spring Data MongoDB)
```properties
spring.data.mongodb.uri=mongodb://localhost:27017/college
```
```java
@Document(collection = "students")
public class Student { @Id private String id; private String name; }

public interface StudentRepository extends MongoRepository<Student, String> {
    List<Student> findByDept(String dept);
}
```

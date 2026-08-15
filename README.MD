# Java Streams & Comparator Practice

A Java practice project focused on learning and applying **Comparator** and **Java Streams** using a simple Product collection.

## 📌 Concepts Covered

### Comparator & Sorting
- `Comparator.comparing()`
- `reversed()`
- `thenComparing()`
- Sorting by price
- Sorting by product name
- Multiple-field sorting

### Java Streams
- `stream()`
- `filter()`
- `map()`
- `sorted()`
- `count()`
- `anyMatch()`
- `allMatch()`
- `noneMatch()`
- `distinct()`
- `findFirst()`
- `findAny()`
- `limit()`
- `skip()`
- `groupingBy()`
- `partitioningBy()`
- `min()`
- `max()`
- `reduce()`
- `summingDouble()`
- `averagingDouble()`
- `toList()`

## 🛒 Product Data

The project uses a simple `Product` model:

| ID | Name | Price |
|---:|---|---:|
| 102 | A | 45,000 |
| 103 | B | 120,000 |
| 109 | C | 120,000 |
| 101 | D | 32,000 |

## 💡 Example

Filter products above ₹50,000:

```java
List<Product> expensiveProducts = products.stream()
        .filter(p -> p.getProductPrice() > 50000)
        .toList();
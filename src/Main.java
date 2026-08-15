import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();


        products.add(new Product(102, "A", 45000));
        products.add(new Product(103, "B", 120000));
        products.add(new Product(109, "C", 120000));
        products.add(new Product(101, "D", 32000));

        products.sort(
                Comparator.comparing(Product::getProductName).thenComparing(Product::getProductPrice));

List<Product> expensive =
        products.stream()
                .filter(product -> product.getProductPrice()>50000)
                        .toList();
        System.out.println(expensive);

    List<String> mapNames = products.stream()
            .map(Product::getProductName)
            .toList();
        System.out.println(mapNames);

    List<String> filterMapNamesOnly = products.stream()
            .filter(product -> product.getProductPrice() >50000)
            .map(Product::getProductName)
            .toList();
    System.out.println(filterMapNamesOnly);

    List<Product> sortedByName = products.stream()
            .sorted(Comparator.comparing(Product::getProductName).reversed())
            .toList();
        System.out.println(sortedByName);

        long count = products.stream()
                .filter(product -> product.getProductPrice()>50000)
                .count();
        System.out.println(count);


        Optional<Product> findFirst = products.stream()
                .filter(product->product.getProductPrice()>50000)
                .findFirst();
        System.out.println(findFirst);


// 1. anyMatch()
// Is ANY product above 100000?
        boolean result = products.stream()
                .anyMatch(p -> p.getProductPrice() > 100000);


// 2. allMatch()
// Are ALL products above 30000?
        boolean result = products.stream()
                .allMatch(p -> p.getProductPrice() > 30000);


// 3. noneMatch()
// Is there NO product below 30000?
        boolean result = products.stream()
                .noneMatch(p -> p.getProductPrice() < 30000);


// 4. distinct()
// Remove duplicate product names
        List<String> result = products.stream()
                .map(Product::getProductName)
                .distinct()
                .toList();


// 5. findAny()
// Find ANY product above 50000
        Optional<Product> result = products.stream()
                .filter(p -> p.getProductPrice() > 50000)
                .findAny();


// 6. findFirst()
// Find FIRST product above 50000
        Optional<Product> result = products.stream()
                .filter(p -> p.getProductPrice() > 50000)
                .findFirst();


// 7. limit()
// Take first 2 products
        List<Product> result = products.stream()
                .limit(2)
                .toList();


// 8. skip()
// Skip first 2 products
        List<Product> result = products.stream()
                .skip(2)
                .toList();


// 9. groupingBy()
// Your current Product has no category,
// so group by product name
        Map<String, List<Product>> result = products.stream()
                .collect(Collectors.groupingBy(Product::getProductName));


// 10. partitioningBy()
// Split products into:
// true  -> price > 50000
// false -> price <= 50000
        Map<Boolean, List<Product>> result = products.stream()
                .collect(Collectors.partitioningBy(
                        p -> p.getProductPrice() > 50000
                ));


// 11. min()
// Cheapest product
        Optional<Product> result = products.stream()
                .min(Comparator.comparing(Product::getProductPrice));


// 12. max()
// Most expensive product
        Optional<Product> result = products.stream()
                .max(Comparator.comparing(Product::getProductPrice));


// 13. reduce()
// Total price
        double result = products.stream()
                .map(Product::getProductPrice)
                .reduce(0.0, (a, b) -> a + b);


// 14. summingInt()
// Your price is double, so use summingDouble()
// Total price
        double result = products.stream()
                .collect(Collectors.summingDouble(Product::getProductPrice));


// 15. averagingDouble()
// Average product price
        double result = products.stream()
                .collect(Collectors.averagingDouble(Product::getProductPrice));


// ================= BASIC STREAMS =================


// 16. filter()
// Products above 50000
        List<Product> result = products.stream()
                .filter(p -> p.getProductPrice() > 50000)
                .toList();


// 17. map()
// Get only product names
        List<String> result = products.stream()
                .map(Product::getProductName)
                .toList();


// 18. sorted() ASC
        List<Product> result = products.stream()
                .sorted(Comparator.comparing(Product::getProductPrice))
                .toList();


// 19. sorted() DESC
        List<Product> result = products.stream()
                .sorted(
                        Comparator.comparing(Product::getProductPrice)
                                .reversed()
                )
                .toList();


// 20. count()
// Count products above 50000
        long result = products.stream()
                .filter(p -> p.getProductPrice() > 50000)
                .count();


// 21. filter + map
// Names of products above 50000
        List<String> result = products.stream()
                .filter(p -> p.getProductPrice() > 50000)
                .map(Product::getProductName)
                .toList();


// 22. filter + sorted
// Expensive products, cheapest first
        List<Product> result = products.stream()
                .filter(p -> p.getProductPrice() > 50000)
                .sorted(Comparator.comparing(Product::getProductPrice))
                .toList();


// 23. sorted + limit
// Top 2 most expensive products
        List<Product> result = products.stream()
                .sorted(
                        Comparator.comparing(Product::getProductPrice)
                                .reversed()
                )
                .limit(2)
                .toList();



    }
}
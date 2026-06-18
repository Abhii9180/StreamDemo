import java.util.*;
import java.util.stream.*;

class Customer {

    private int id;
    private String name;
    private String city;
    private double balance;

    public Customer(int id, String name, String city, double balance) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + city + " " + balance;
    }
}

public class StreamDemo {

    public static void main(String[] args) {

        List<Customer> customers = Arrays.asList(
                new Customer(101, "Rahul", "Bangalore", 50000),
                new Customer(102, "Amit", "Delhi", 70000),
                new Customer(103, "Priya", "Bangalore", 90000),
                new Customer(104, "Neha", "Mumbai", 40000),
                new Customer(105, "Karan", "Delhi", 85000)
        );

        // 1. Filter
        List<Customer> richCustomers =
                customers.stream()
                         .filter(c -> c.getBalance() > 60000)
                         .collect(Collectors.toList());

        System.out.println("Rich Customers:");
        richCustomers.forEach(System.out::println);


        // 2. Map
        List<String> names =
                customers.stream()
                         .map(Customer::getName)
                         .collect(Collectors.toList());

        System.out.println("\nNames:");
        System.out.println(names);


        // 3. Count
        long count =
                customers.stream()
                         .filter(c -> c.getCity().equals("Delhi"))
                         .count();

        System.out.println("\nDelhi Customers = " + count);


        // 4. Sorted
        List<Customer> sortedCustomers =
                customers.stream()
                         .sorted(
                             Comparator.comparing(Customer::getBalance)
                         )
                         .collect(Collectors.toList());

        System.out.println("\nSorted By Balance:");

        sortedCustomers.forEach(System.out::println);


        // 5. Max Balance Customer
        Customer maxCustomer =
                customers.stream()
                         .max(
                            Comparator.comparing(Customer::getBalance)
                         )
                         .orElse(null);

        System.out.println("\nHighest Balance Customer:");
        System.out.println(maxCustomer);


        // 6. Total Balance
        double totalBalance =
                customers.stream()
                         .map(Customer::getBalance)
                         .reduce(0.0, Double::sum);

        System.out.println("\nTotal Balance = " + totalBalance);


        // 7. Group By City
        Map<String, List<Customer>> cityWiseCustomers =
                customers.stream()
                         .collect(
                             Collectors.groupingBy(
                                 Customer::getCity
                             )
                         );

        System.out.println("\nGroup By City:");

        cityWiseCustomers.forEach((city, customerList) -> {
            System.out.println(city + " -> " + customerList);
        });


        // 8. Any Match
        boolean exists =
                customers.stream()
                         .anyMatch(c -> c.getBalance() > 100000);

        System.out.println("\nAny Customer > 100000 ? " + exists);


        // 9. All Match
        boolean allPositive =
                customers.stream()
                         .allMatch(c -> c.getBalance() > 0);

        System.out.println("All Balances Positive ? " + allPositive);


        // 10. Find First
        Customer first =
                customers.stream()
                         .filter(c -> c.getCity().equals("Bangalore"))
                         .findFirst()
                         .orElse(null);

        System.out.println("\nFirst Bangalore Customer:");
        System.out.println(first);
    }
}
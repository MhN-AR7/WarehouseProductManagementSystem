package ir.maktabsharif.warehouse.console;

import ir.maktabsharif.warehouse.exception.InvalidDataException;
import ir.maktabsharif.warehouse.exception.ProductNotFoundException;
import ir.maktabsharif.warehouse.exception.SupplierNotFoundException;
import ir.maktabsharif.warehouse.model.Product;
import ir.maktabsharif.warehouse.model.Supplier;
import ir.maktabsharif.warehouse.service.product.ProductService;
import ir.maktabsharif.warehouse.service.product.impl.ProductServiceImpl;
import ir.maktabsharif.warehouse.service.supplier.SupplierService;
import ir.maktabsharif.warehouse.service.supplier.impl.SupplierServiceImpl;
import ir.maktabsharif.warehouse.thread.EmployeeOne;
import ir.maktabsharif.warehouse.thread.EmployeeTwo;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class MainApp {
    static void main() {
        ProductService productService = new ProductServiceImpl();
        SupplierService supplierService = new SupplierServiceImpl();

        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("""
                    ==== Warehouse Product Management System ====
                    1. Add Product
                    2. Find Product By ID
                    3. Show All Products
                    4. Show Products With Quantity Below a Number
                    5. Update Product
                    6. Delete Product
                    7. Add Supplier
                    8. Find Supplier By ID
                    9. Show All Suppliers
                    10. Update Supplier
                    11. Delete Supplier
                    12. Reports
                    13. Thread Simulation
                    0. Exit
                    """);

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    try {
                        System.out.println("\n---- Adding Product ----\n");
                        System.out.println("Enter Product's Name: ");
                        String name = input.nextLine();
                        System.out.println("Enter " + name + "'s Price: ");
                        BigDecimal price = input.nextBigDecimal();
                        input.nextLine();
                        System.out.println("Enter " + name + "'s Quantity: ");
                        Integer quantity = input.nextInt();
                        input.nextLine();

                        Long id = productService.register(new Product(name, price, quantity));
                        System.out.println("\nProduct Added Successfully With ID: " + id);
                    }
                    catch (InvalidDataException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        System.out.println("\n---- Finding Product By ID ----\n");
                        System.out.println("Enter Product's ID: ");
                        Long id = input.nextLong();
                        input.nextLine();
                        System.out.println(productService.getById(id));
                    }
                    catch (InvalidDataException | ProductNotFoundException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        System.out.println("\n---- All Products ----\n");
                        productService.getAll().forEach(System.out::println);
                    }
                    catch (ProductNotFoundException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 4:
                    try {
                        System.out.println("\n---- Showing Products With Quantity Below a Number ----\n");
                        System.out.println("Enter a Quantity Number: ");
                        Integer belowNum = input.nextInt();
                        input.nextLine();
                        List<Product> products = productService.getProductsQuantityBelow(belowNum);
                        products.forEach(System.out::println);
                    }
                    catch (InvalidDataException | ProductNotFoundException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 5:
                    try {
                        System.out.println("\n---- Updating Product ----\n");
                        System.out.println("Enter Product's ID: ");
                        Long id = input.nextLong();
                        input.nextLine();
                        System.out.println("Enter New Name: ");
                        String name = input.nextLine();
                        System.out.println("Enter New Price: ");
                        BigDecimal price = input.nextBigDecimal();
                        input.nextLine();
                        System.out.println("Enter New Quantity: ");
                        Integer quantity = input.nextInt();
                        input.nextLine();

                        Product newProduct = productService.change(new Product(id, name, price, quantity));

                        System.out.println("\nProduct Updated Successfully!\n" + newProduct);
                    }
                    catch (InvalidDataException | ProductNotFoundException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 6:
                    try {
                        System.out.println("\n---- Deleting Product ----\n");
                        System.out.println("Enter Product's ID: ");
                        Long id = input.nextLong();
                        input.nextLine();

                        id = productService.delete(id);

                        System.out.println("\nProduct Deleted Successfully With ID: " + id);
                    }
                    catch (InvalidDataException | ProductNotFoundException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 7:
                    try {
                        System.out.println("\n---- Adding Supplier ----\n");
                        System.out.println("Enter Supplier's Company Name: ");
                        String companyName = input.nextLine();
                        System.out.println("Enter Supplier's Phone Number: ");
                        String phone = input.nextLine();

                        Long id = supplierService.register(new Supplier(companyName, phone));
                        System.out.println("\nSupplier Added Successfully With ID: " + id);
                    }
                    catch (InvalidDataException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 8:
                    try {
                        System.out.println("\n---- Finding Supplier By ID ----\n");
                        System.out.println("Enter Supplier's ID: ");
                        Long id = input.nextLong();
                        input.nextLine();
                        System.out.println(supplierService.getById(id));
                    }
                    catch (InvalidDataException | SupplierNotFoundException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 9:
                    try {
                        System.out.println("\n---- All Suppliers ----\n");
                        supplierService.getAll().forEach(System.out::println);
                    }
                    catch (SupplierNotFoundException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 10:
                    try {
                        System.out.println("\n---- Updating Supplier ----\n");
                        System.out.println("Enter Supplier's ID: ");
                        Long id = input.nextLong();
                        input.nextLine();
                        System.out.println("Enter New Company Name: ");
                        String companyName = input.nextLine();
                        System.out.println("Enter New Phone Number: ");
                        String phone = input.nextLine();

                        Supplier newSupplier = supplierService.change(new Supplier(id, companyName, phone));
                        System.out.println("\nSupplier Updated Successfully!\n" + newSupplier);
                    }
                    catch (InvalidDataException | SupplierNotFoundException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 11:
                    try {
                        System.out.println("\n---- Deleting Supplier ----\n");
                        System.out.println("Enter Supplier's ID: ");
                        Long id = input.nextLong();
                        input.nextLine();

                        id = supplierService.delete(id);

                        System.out.println("\nSupplier Deleted Successfully With ID: " + id);
                    }
                    catch (InvalidDataException | SupplierNotFoundException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 12:
                    try {
                        System.out.println("\n--- Product Reports ----\n");
                        System.out.println("\nNumber of Products: " + productService.getNumberOfProducts());
                        System.out.println("\nAverage Product Price: " + productService.getAverageProductPrice());
                        System.out.println("\nMost Expensive Products: ");
                        productService.getMostExpensiveProducts().forEach(System.out::println);
                    }
                    catch (ProductNotFoundException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 13:
                    Thread employeeOne = new Thread(new EmployeeOne());
                    Thread employeeTwo = new Thread(new EmployeeTwo());

                    try {
                        System.out.println("\n---- Thread Simulator ----\n");
                        employeeOne.start();
                        employeeTwo.start();

                        employeeOne.join();
                        employeeTwo.join();

                        System.out.println("\nAll Products Have Been Registered!");
                    }
                    catch (RuntimeException | InterruptedException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 0:
                    input.close();
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid Choice!\nTry Again.");
            }
        }
    }
}

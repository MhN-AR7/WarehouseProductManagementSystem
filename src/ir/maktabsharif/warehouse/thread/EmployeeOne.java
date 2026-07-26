package ir.maktabsharif.warehouse.thread;

import ir.maktabsharif.warehouse.model.Product;
import ir.maktabsharif.warehouse.service.product.ProductService;
import ir.maktabsharif.warehouse.service.product.impl.ProductServiceImpl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

public class EmployeeOne implements Runnable{
    ProductService productService = new ProductServiceImpl();
    Random random = new Random();

    @Override
    public void run() {
        try {
            System.out.println("Employee 1 is Registering Product...");
            Thread.sleep(2000);
            double randomValue = 5 + 99999995 * random.nextDouble();
            productService.register(new Product("Thread1 Added", BigDecimal.valueOf(randomValue).setScale(2, RoundingMode.HALF_UP), random.nextInt(Integer.MAX_VALUE)));
            System.out.println("Employee 1 Finished!");
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

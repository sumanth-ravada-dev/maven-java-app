package com.trainingmug.maven;

import com.trainingmug.maven.model.Product;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
        System.out.println("Hello World!");
        Product product = new Product();
        product.setId(1111);
        product.setName("product1");
        System.out.println(product);

        Product product2 = new Product(2222, "product2");
        System.out.println(product2);

        Product product3 = Product.builder().id(3333).name("product3").build();
        System.out.println(product3);
    }
}

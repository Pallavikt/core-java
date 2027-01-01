package com.xworkz.collectionframework.list.product.streams;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.Collections.min;

public class ProductRunner {
    public static void main(String[] args) {

        List<ProductDto> product = new LinkedList<>();

        product.add(new ProductDto(1, "Wireless Mouse", "Logitech", "Electronics", "Ergonomic 2.4GHz wireless mouse", 29.99, 120, 15, 24));
        product.add(new ProductDto(2, "Mechanical Keyboard", "Keychron", "Electronics", "RGB backlit tactile mechanical keyboard", 89.50, 9, 10, 24));
        product.add(new ProductDto(3, "27-Inch Monitor", "Dell", "Electronics", "Full HD IPS anti-glare desktop monitor", 199.99, 7, 4, 36));
        product.add(new ProductDto(4, "Running Shoes", "Nike", "Footwear", "Lightweight breathable road running shoes", 110.00, 95, 20, 12));
        product.add(new ProductDto(5, "Cotton T-Shirt", "Uniqlo", "Apparel", "100% organic crew neck casual t-shirt", 19.90, 250, 50, 2));
        product.add(new ProductDto(6, "Denim Jeans", "Levi's", "Apparel", "Classic slim-fit dark wash denim jeans", 65.00, 140, 25, 12));
        product.add(new ProductDto(7, "Stainless Steel Water Bottle", "Hydro Flask", "Accessories", "32 oz insulated vacuum water bottle", 44.95, 180, 30, 60));
        product.add(new ProductDto(8, "Laptop Backpack", "Samsonite", "Bags", "Water-resistant 15.6-inch travel backpack", 79.99, 60, 12, 36));
        product.add(new ProductDto(9, "Noise-Canceling Headphones", "Sony", "Audio", "Over-ear wireless Bluetooth headphones", 249.99, 55, 10, 24));
        product.add(new ProductDto(10, "Coffee Maker", "Breville", "Home Appliances", "Programmable 12-cup drip coffee machine", 149.00, 35, 7, 24));
        product.add(new ProductDto(11, "Yoga Mat", "Lululemon", "Fitness", "Non-slip 5mm cushioned exercise mat", 78.00, 110, 20, 12));
        product.add(new ProductDto(12, "Ceramic Dinner Set", "Corelle", "Kitchenware", "16-piece chip-resistant dining set", 59.99, 50, 10, 36));
        product.add(new ProductDto(13, "LED Desk Lamp", "Philips", "Lighting", "Dimmable eye-care table lamp with USB port", 34.50, 130, 25, 24));
        product.add(new ProductDto(14, "Gaming Chair", "Secretlab", "Furniture", "Adjustable lumbar support ergonomic chair", 399.00, 25, 5, 60));
        product.add(new ProductDto(15, "Bluetooth Speaker", "JBL", "Audio", "Portable waterproof stereo speaker", 99.95, 85, 15, 12));
        product.add(new ProductDto(16, "Smartwatch", "Garmin", "Wearables", "GPS fitness tracker with heart rate monitor", 229.00, 45, 10, 24));
        product.add(new ProductDto(17, "Air Fryer", "Ninja", "Home Appliances", "4-quart compact digital air fryer", 119.99, 65, 12, 24));
        product.add(new ProductDto(18, "Hardcover Notebook", "Moleskine", "Stationery", "Classic ruled 240-page pocket notebook", 22.95, 300, 50, 12));
        product.add(new ProductDto(19, "Electric Toothbrush", "Oral-B", "Personal Care", "Rechargeable toothbrush with pressure sensor", 69.99, 90, 18, 24));
        product.add(new ProductDto(20, "Sunglasses", "Ray-Ban", "Accessories", "Polarized classic aviator UV400 sunglasses", 163.00, 70, 15, 24));

        for (ProductDto product1: product){
            System.out.println("Product Info: "+product1);
        }

        System.out.println();
        System.out.println();

        for (ProductDto product1 : product) {
            System.out.println("Product Name: " + product1.getName());
        }

        System.out.println();
        System.out.println();

        for (ProductDto product1 : product) {
            if(product1.getDiscount()>10)
                System.out.println("Product with discount>10% : " + product1);
        }

        System.out.println();
        System.out.println();

        List<ProductDto> warrantyProducts = new ArrayList<>();
        for (ProductDto product1 : product) {
            if (product1.getWarranty() < 3) {
                warrantyProducts.add(product1);
            }
        }
        System.out.println("collection of products whose warranty less than 3: "+warrantyProducts);

        System.out.println();
        System.out.println();

        List<ProductDto> qualityPrducts = new ArrayList<>();
        for (ProductDto product1: product){
            if (product1.getQuantity()>5)
               qualityPrducts.add(product1);
        }
        for (ProductDto product1: qualityPrducts) {
            System.out.println("products whose quality greater than 5: " + product1);
        }

        System.out.println();
        System.out.println();

        List<String> manufacturer = new ArrayList<>();
        for (ProductDto product1: product){
            manufacturer.add(product1.getManufacturer());
        }
        for (String p : manufacturer){
        System.out.println("Manufacturers of all the products:"+p);
        }

        System.out.println();
        System.out.println();

        ProductDto minDiscount = product.get(0);
        for (ProductDto product1 : product) {
            if (product1.getDiscount() < minDiscount.getDiscount()) {
                minDiscount = product1;
            }
        }
        System.out.println("Minimum Discount Product: " + minDiscount);

        System.out.println();
        System.out.println();

        ProductDto maxCost = product.get(0);
        for (ProductDto product1 : product) {
            if (product1.getCostPerItem() > maxCost.getCostPerItem()) {
                maxCost = product1;
            }
        }
        System.out.println("Maximum Cost Product: " + maxCost);

        Stream stream = product.stream();
        Function<ProductDto, String> function = (productDto) -> {
          return productDto.getName();
        };

        Stream<String> productName = stream.map(function);

        List list = productName.collect(Collectors.toList());
        System.out.println("List of product names : "+list);

        // OR //

        List<String> list1 = product.stream().map(productDto -> productDto.getName()).
                collect(Collectors.toList());
        System.out.println("List of product names : "+list1);
    }
}
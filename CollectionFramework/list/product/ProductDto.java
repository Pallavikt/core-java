package com.xworkz.collectionframework.list.product;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@EqualsAndHashCode
@ToString

public class ProductDto {
    private int id;
    private String name;
    private String type;
    private String manufacturedDate;
    private String manufacturer;
    private double costPerItem;
    private double discount;
    private int quantity;
    private int warranty;

}
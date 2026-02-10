package com.hartford.product.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="products")

public class Product {
    @Id
    public Integer id;
    public String productName;
    public String description;
    public double price;
    public Integer quantity;
}

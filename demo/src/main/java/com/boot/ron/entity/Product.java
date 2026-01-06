package com.boot.ron.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotNull(message = "Product name cannot be null")
    private String name;
    @NotNull(message = "price cannot be null")
    @Min(value = 0, message = "Value must be greater than 0")
    @Max(value = 100, message = "Value should be less tha 100")
    private Integer price;
    @Size(max=25, message = "Description cannot exceed 5 characters")
    private String description;
    private Integer stock;
}

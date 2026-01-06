package com.boot.ron.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;
@Entity
@Table(name = "ORDERS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Past(message =
            "Order date must be in the past")
    private LocalDate orderDate;

    @PastOrPresent(message =
            "Payment date must be in the past or present")
    private LocalDate paymentDate;

    @Future(message =
            "Delivery date must be in the future")
    private LocalDate deliveryDate;

    @FutureOrPresent(message =
            "Shipment date must be in the present or future")
    private LocalDate shipmentDate;

    @Email(message = "Customer email should be valid")
    private String customerEmail;

    @Pattern(regexp = "^[A-Za-z0-9]+$",
            message = "Order reference must be alphanumeric")
    private String orderReference;

    @AssertTrue(message = "Order must be confirmed")
    private Boolean confirmed;

}

package com.example.customer_service.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "customers")
@Setter
@Getter
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
public class Customer {

    @GeneratedValue(strategy = GenerationType.IDENTITY)@Id

    private Long id;
    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private String city;
    // private List<Long>orderId;

}

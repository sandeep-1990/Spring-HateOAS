package com.practice.userapp.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "t_users")
@Data
public class User {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "address")
    private String address;

}

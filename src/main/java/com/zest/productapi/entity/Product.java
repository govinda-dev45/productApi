package com.zest.productapi.entity;

import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.*;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;
    private String createdBy;
    private LocalDateTime createdOn;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<Item> items;
}

package com.ecom.productcatalog.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import lombok.Data;
import lombok.ToString;
import lombok.EqualsAndHashCode;

@Entity
@Data
@ToString(exclude = "category")
@EqualsAndHashCode(exclude = "category")
public class Product {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private String imageurl;
    private Double price;
    
    @ManyToOne
    @JoinColumn(name="category_id", nullable=false)
    @JsonManagedReference
    private Category category;
}
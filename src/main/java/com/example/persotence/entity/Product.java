package com.example.persotence.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "product")

public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_product")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_category", nullable = false, referencedColumnName = "id_category")
    private Category category;

    @Column(name = "product_name", length = 100)
    private String productName;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "id_brand", length = 200, nullable = false)
    private String idBrand;

    @Column(name = "brand_name", length = 200, nullable = false)
    private String brandName;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    private Integer quantity;

    @Column(name = "sale_price", precision = 10, scale = 2)
    private BigDecimal salePrice;

    @Column(name = "image_url", length = 2500)
    private String imageUrl;

    @Column(length = 20)
    private String color;

    @Column(length = 5)
    private String size;

    @Column(length = 200)
    private String fabric;

    @Column(name = "create_at")
    private LocalDateTime createAt;

    @Column(name = "end_at")
    private LocalDateTime endAt;

    @Column(name = "start_at")
    private LocalDateTime startAt;
}

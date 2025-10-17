package com.app.ExcelToDB.details.models;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "blr_customer_params")
public class BlrCustomerParam {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paramName;
    private String dataType;
    private Boolean optional;
    private Integer minLength;
    private Integer maxLength;
    private String minValue;
    private String maxValue;
    private Boolean visibility;

    @Column(name = "is_unique")   
    private Boolean unique;

    private String regex;

    @Column(name = "param_values", columnDefinition = "TEXT") 
    private String values;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sheet1_id")
    private Sheet1DB sheet1;
}

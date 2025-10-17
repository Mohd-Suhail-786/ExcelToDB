package com.app.ExcelToDB.details.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "blr_response_params")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlrResponseParam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paramName;
    private String dataType;
    private Boolean optional;
    private Integer minLength;
    private Integer maxLength;
    private Double minValue;
    private Double maxValue;
    private Boolean visibility;

    @Column(name = "unique_param") 
    private Boolean uniqueParam;

    private String regex;
    private String valuesText;

    
    @ManyToOne
    @JoinColumn(name = "sheet1_id")
    private Sheet1DB sheet1;
}

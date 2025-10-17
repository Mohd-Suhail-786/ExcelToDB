package com.app.ExcelToDB.details.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "blr_additional_info_payment")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlrAdditionalInfoPayment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paramName;
    private String paramValue;   
    private String dataType;
    private Boolean optional;

    @ManyToOne
    @JoinColumn(name = "sheet1_id")
    private Sheet1DB sheet1;
}

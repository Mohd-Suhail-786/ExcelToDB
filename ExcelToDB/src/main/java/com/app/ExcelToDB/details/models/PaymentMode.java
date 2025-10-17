package com.app.ExcelToDB.details.models;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "payment_modes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentMode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paymentMode;
    private Long maxLimit;
    private Long minLimit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sheet1_id")
    private Sheet1DB sheet1;
}

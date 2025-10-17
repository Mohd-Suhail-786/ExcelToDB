package com.app.ExcelToDB.details.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "payment_modes_402")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentMode402 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mode;

    @ManyToOne
    @JoinColumn(name = "sheet1_id")  
    private Sheet1DB sheet1;
}

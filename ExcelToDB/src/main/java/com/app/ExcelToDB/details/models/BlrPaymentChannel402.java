package com.app.ExcelToDB.details.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlrPaymentChannel402 {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String channel;   

    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sheet1_id")
    private Sheet1DB sheet1;
}

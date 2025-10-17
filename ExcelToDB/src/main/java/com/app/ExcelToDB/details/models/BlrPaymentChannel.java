
package com.app.ExcelToDB.details.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "payment_channels")
public class BlrPaymentChannel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("paymentChannel")
    private String paymentChannel;


    @JsonProperty("maxLimit")
    private Long maxLimit;

    @JsonProperty("minLimit")
    private Long minLimit;

    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sheet1_id")
    private Sheet1DB sheet1;
}


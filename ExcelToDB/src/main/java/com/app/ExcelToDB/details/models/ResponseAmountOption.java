package com.app.ExcelToDB.details.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "response_amount_options")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseAmountOption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @ElementCollection
    @CollectionTable(
        name = "response_amount_breakup_set",
        joinColumns = @JoinColumn(name = "response_amount_option_id")
    )
    @Column(name = "breakup_value")
    private List<String> amountBreakupSet;

    
    @ManyToOne
    @JoinColumn(name = "sheet1_id")
    private Sheet1DB sheet1;
}

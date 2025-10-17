package com.app.ExcelToDB.details.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "plan_additional_info")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlanAdditionalInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "blr_plan_additional_info")
    private String info;  

   
    @ManyToOne
    @JoinColumn(name = "sheet1_id")  
    private Sheet1DB sheet1;
}

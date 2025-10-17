package com.app.ExcelToDB.details.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "plan_response_param")   
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlanResponseParam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paramName;   
    private String dataType;    

    
    @ManyToOne
    @JoinColumn(name = "sheet1_id")
    private Sheet1DB sheet1;
}

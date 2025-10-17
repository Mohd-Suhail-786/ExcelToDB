package com.app.ExcelToDB.details.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cust_param_group")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustParamGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "groupName") 
    private String groups;  

    @ManyToOne
    @JoinColumn(name = "sheet1_id")
    private Sheet1DB sheet1;
}

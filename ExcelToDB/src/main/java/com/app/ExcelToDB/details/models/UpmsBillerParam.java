package com.app.ExcelToDB.details.models;

//import jakarta.persistence.Column; 
import jakarta.persistence.Entity;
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
@Table(name = "upms_biller_param_detail")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class UpmsBillerParam {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	   
	    private String name;  
	    private String dataType;

	   
	    @ManyToOne
	    @JoinColumn(name = "sheet1_id")  
	    private Sheet1DB sheet1;
}

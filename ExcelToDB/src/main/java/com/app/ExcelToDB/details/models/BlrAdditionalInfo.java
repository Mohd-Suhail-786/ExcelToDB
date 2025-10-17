package com.app.ExcelToDB.details.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "blr_additional_info")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlrAdditionalInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paramName;
    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String paramValue;
    private String dataType;
    private Boolean optional;

    @ManyToOne
    @JoinColumn(name = "sheet1_id")
    private Sheet1DB sheet1;
}

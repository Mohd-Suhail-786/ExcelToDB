package com.app.ExcelToDB.details.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.ExcelToDB.details.models.Sheet3DB;

@Repository
public interface Sheet3Repository extends JpaRepository<Sheet3DB, Long>{

}

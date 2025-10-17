package com.app.ExcelToDB.details.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.ExcelToDB.details.models.Sheet1DB;

@Repository
public interface Sheet1Repository extends JpaRepository<Sheet1DB, Long>{

}

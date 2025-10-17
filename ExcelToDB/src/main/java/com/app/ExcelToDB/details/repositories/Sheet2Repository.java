package com.app.ExcelToDB.details.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.ExcelToDB.details.models.Sheet2DB;

@Repository
public interface Sheet2Repository extends JpaRepository<Sheet2DB, Long>{

}

package com.app.ExcelToDB.details.services;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.app.ExcelToDB.details.models.Sheet3DB;
import com.app.ExcelToDB.details.repositories.Sheet3Repository;

import jakarta.transaction.Transactional;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class Sheet3Service {
	
	 private  Sheet3Repository sheet3Repository;
	 public Sheet3Service(Sheet3Repository sheet3Repository) {
	        this.sheet3Repository = sheet3Repository;
	    }

	 @Transactional
	    public List<Sheet3DB> save(MultipartFile file) throws Exception {
	        List<Sheet3DB> sheet3dbs = parseExcel(file);
	        return sheet3Repository.saveAll(sheet3dbs);
	    }

	    public List<Sheet3DB> parseExcel(MultipartFile file) throws Exception {
	        List<Sheet3DB> list = new ArrayList<>();
	        try (InputStream is = file.getInputStream();
	             Workbook workbook = new XSSFWorkbook(is)) {

	            Sheet sheet = workbook.getSheetAt(2);
	            Iterator<Row> rows = sheet.iterator();

	            // assume first row is header -> skip
	            if (rows.hasNext()) rows.next();

	            while (rows.hasNext()) {
	                Row currentRow = rows.next();
	                String city_id = getCellValueAsString(currentRow.getCell(0));
	                String city_name = getCellValueAsString(currentRow.getCell(1));
	                String state_id = getCellValueAsString(currentRow.getCell(2));
	               

	                // skip empty row validations
	                if ((city_id == null || city_id.isBlank()) && (city_name == null ||city_name.isBlank())) {
	                    continue;
	                }

	                Sheet3DB s3 = new Sheet3DB(null, city_id, city_name, state_id);
	                list.add(s3);
	            }
	        } catch (Exception e) {
	            throw new Exception("Failed to parse Excel file: " + e.getMessage(), e);
	        }
	        return list;
	    }

	    private String getCellValueAsString(Cell cell) {
	        if (cell == null) return "";
	        return switch (cell.getCellType()) {
	            case STRING -> cell.getStringCellValue();
	            case NUMERIC -> {
	                if (DateUtil.isCellDateFormatted(cell)) {
	                    yield String.valueOf(cell.getDateCellValue());
	                } else {
	                    // remove .0 if integer-like
	                    double d = cell.getNumericCellValue();
	                    if (d == Math.floor(d)) yield String.valueOf((long) d);
	                    else yield String.valueOf(d);
	                }
	            }
	            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
	            case FORMULA -> cell.getCellFormula();
	            default -> "";
	        };
	    }

	    public List<Sheet3DB> findAll() {
	        return sheet3Repository.findAll();
	    }
	}
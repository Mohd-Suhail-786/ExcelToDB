package com.app.ExcelToDB.details.services;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.app.ExcelToDB.details.models.Sheet2DB;
import com.app.ExcelToDB.details.repositories.Sheet2Repository;

import jakarta.transaction.Transactional;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class Sheet2Service {
	
	 private  Sheet2Repository sheet2Repository;
	 public Sheet2Service(Sheet2Repository sheet2Repository) {
	        this.sheet2Repository = sheet2Repository;
	    }

	 @Transactional
	    public List<Sheet2DB> save(MultipartFile file) throws Exception {
	        List<Sheet2DB> sheet2dbs = parseExcel(file);
	        return sheet2Repository.saveAll(sheet2dbs);
	    }

	    public List<Sheet2DB> parseExcel(MultipartFile file) throws Exception {
	        List<Sheet2DB> list = new ArrayList<>();
	        try (InputStream is = file.getInputStream();
	             Workbook workbook = new XSSFWorkbook(is)) {

	            Sheet sheet = workbook.getSheetAt(1);
	            Iterator<Row> rows = sheet.iterator();

	            // assume first row is header -> skip
	            if (rows.hasNext()) rows.next();

	            while (rows.hasNext()) {
	                Row currentRow = rows.next();
	                String state_id = getCellValueAsString(currentRow.getCell(0));
	                String state_name = getCellValueAsString(currentRow.getCell(1));
	                String state_code = getCellValueAsString(currentRow.getCell(2));
	                String gst_state_code = getCellValueAsString(currentRow.getCell(3));
	               

	                // skip empty row validations
	                if ((state_id  == null ||state_id .isBlank()) && (state_name == null ||state_name.isBlank()) && (state_code == null ||state_code.isBlank()) && (gst_state_code == null ||gst_state_code.isBlank())) {
	                    continue;
	                }

	                Sheet2DB s2 = new Sheet2DB(null, state_id, state_name, state_code, gst_state_code);
	                list.add(s2);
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

	    public List<Sheet2DB> findAll() {
	        return sheet2Repository.findAll();
	    }
	}
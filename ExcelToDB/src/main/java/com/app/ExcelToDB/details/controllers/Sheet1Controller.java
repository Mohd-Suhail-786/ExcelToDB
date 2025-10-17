package com.app.ExcelToDB.details.controllers;
import com.app.ExcelToDB.details.models.Sheet1DB;
import com.app.ExcelToDB.details.services.Sheet1Service;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
public class Sheet1Controller {
	
	private  Sheet1Service sheet1Service;
	public Sheet1Controller(Sheet1Service sheet1Service) {
        this.sheet1Service = sheet1Service;
    }

	 @GetMapping("/sheet1")
	    public String index() {
	        return "details/upload1";
	    }

	    @PostMapping("/upload/sheet1")
	    public String uploadFile(@RequestParam("file") MultipartFile file, Model model) {
	        try {
	            if (file.isEmpty()) {
	                model.addAttribute("message", "Please select a file to upload");
	                return "details/upload1";
	            }
	            List<Sheet1DB> saved = sheet1Service.save(file);
	            model.addAttribute("message", "Successfully uploaded and saved " + saved.size() + " records.");
	            model.addAttribute("sheet1dbs", sheet1Service.findAll());
	            return "details/list1";
	        } catch (Exception e) {
	            model.addAttribute("message", "Error: " + e.getMessage());
	            return "details/upload1";
	        }
	    }

	    @GetMapping("/list/sheet1")
	    public String list(Model model) {
	        List<Sheet1DB> sheet1dbs = sheet1Service.findAll();
	        model.addAttribute("sheet1dbs", sheet1dbs);
	        return "details/list1";
	    }
}


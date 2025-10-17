package com.app.ExcelToDB.details.controllers;
import com.app.ExcelToDB.details.models.Sheet3DB;
import com.app.ExcelToDB.details.services.Sheet3Service;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
public class Sheet3Controller {
	
	private  Sheet3Service sheet3Service;
	public Sheet3Controller(Sheet3Service sheet3Service) {
        this.sheet3Service = sheet3Service;
    }

	 @GetMapping("/sheet3")
	    public String index() {
	        return "details/upload3";
	    }

	    @PostMapping("/upload/sheet3")
	    public String uploadFile(@RequestParam("file") MultipartFile file, Model model) {
	        try {
	            if (file.isEmpty()) {
	                model.addAttribute("message", "Please select a file to upload");
	                return "details/upload3";
	            }
	            List<Sheet3DB> saved = sheet3Service.save(file);
	            model.addAttribute("message", "Successfully uploaded and saved " + saved.size() + " records.");
	            model.addAttribute("sheet3dbs", sheet3Service.findAll());
	            return "details/list3";
	        } catch (Exception e) {
	            model.addAttribute("message", "Error: " + e.getMessage());
	            return "details/upload3";
	        }
	    }

	    @GetMapping("/list/sheet3")
	    public String list(Model model) {
	        List<Sheet3DB> sheet3dbs = sheet3Service.findAll();
	        model.addAttribute("sheet3dbs", sheet3dbs);
	        return "details/list3";
	    }
}


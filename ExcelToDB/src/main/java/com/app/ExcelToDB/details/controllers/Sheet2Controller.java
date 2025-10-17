package com.app.ExcelToDB.details.controllers;
import com.app.ExcelToDB.details.models.Sheet2DB;
import com.app.ExcelToDB.details.services.Sheet2Service;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
public class Sheet2Controller {
	
	private  Sheet2Service sheet2Service;
	public Sheet2Controller(Sheet2Service sheet2Service) {
        this.sheet2Service = sheet2Service;
    }

	 @GetMapping("/sheet2")
	    public String index() {
	        return "details/upload2";
	    }

	    @PostMapping("/upload/sheet2")
	    public String uploadFile(@RequestParam("file") MultipartFile file, Model model) {
	        try {
	            if (file.isEmpty()) {
	                model.addAttribute("message", "Please select a file to upload");
	                return "details/upload3";
	            }
	            List<Sheet2DB> saved = sheet2Service.save(file);
	            model.addAttribute("message", "Successfully uploaded and saved " + saved.size() + " records.");
	            model.addAttribute("sheet2dbs", sheet2Service.findAll());
	            return "details/list2";
	        } catch (Exception e) {
	            model.addAttribute("message", "Error: " + e.getMessage());
	            return "details/upload2";
	        }
	    }

	    @GetMapping("/list/sheet2")
	    public String list(Model model) {
	        List<Sheet2DB> sheet2dbs = sheet2Service.findAll();
	        model.addAttribute("sheet2dbs", sheet2dbs);
	        return "details/list2";
	    }
}


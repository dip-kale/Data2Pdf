package com.example.demoproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demoproject.entity.Employee;
import com.example.demoproject.response.ResponseMessage;
import com.example.demoproject.service.CsvService;

@RestController
@RequestMapping("file")
public class CsvController {

	@Autowired
	private CsvService service;

	@PostMapping("/upload")
	public ResponseEntity<ResponseMessage> uploadFile(@RequestParam("file") MultipartFile file) {
		if (service.hasCsvFormat(file)) {
			service.processAndSaveData(file);
			return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage("uploaded th file"+file.getOriginalFilename()));
			
		}
		return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(new ResponseMessage("Please upload csv file"));
	}

	
	
    // Get saved data
	   @GetMapping
	    public ResponseEntity<Object> getAll() {
	        return ResponseEntity.ok(service.getAllEmployee());
	    }
}

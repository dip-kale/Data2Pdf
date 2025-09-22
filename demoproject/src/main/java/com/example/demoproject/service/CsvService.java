package com.example.demoproject.service;

import org.springframework.web.multipart.MultipartFile;

public interface CsvService {

   

	public boolean hasCsvFormat(MultipartFile file) ;

	public void processAndSaveData(MultipartFile file);

	public Object getAllEmployee();
}


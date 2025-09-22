package com.example.demoproject.controller;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demoproject.entity.Employee;
import com.example.demoproject.repository.EmployeeRepository;
import com.example.demoproject.service.PdfService;

@Controller
public class PdfController {

    @Autowired
    private EmployeeRepository emprepo;

    @GetMapping(value = "/openpdf/employee", produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<InputStreamResource> employeeReport() throws IOException {
        List<Employee> employees = (List<Employee>) emprepo.findAll();

        ByteArrayInputStream bis = PdfService.employeePDFReport(employees);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "inline; filename=employees.pdf");

        return ResponseEntity
                .ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(bis));
    }
}

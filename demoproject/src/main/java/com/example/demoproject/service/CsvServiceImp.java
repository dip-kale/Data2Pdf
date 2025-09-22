package com.example.demoproject.service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demoproject.entity.Employee;
import com.example.demoproject.repository.EmployeeRepository;

@Service
public class CsvServiceImp implements CsvService {

    @Autowired
    private EmployeeRepository repo;

    @Override
    public boolean hasCsvFormat(MultipartFile file) {
        String type = "text/csv";
        return type.equals(file.getContentType());
    }

    @Override
    public void processAndSaveData(MultipartFile file) {
        try {
            List<Employee> employees = csvToEmp(file.getInputStream());
            repo.saveAll(employees);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private List<Employee> csvToEmp(InputStream inputStream) {
        try (
            BufferedReader fileReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            CSVParser csvParser = new CSVParser(fileReader, CSVFormat.DEFAULT
                    .withFirstRecordAsHeader()
                    .withIgnoreHeaderCase()
                    .withTrim());
        ) {
            List<Employee> employees = new ArrayList<>();

            for (CSVRecord csvRecord : csvParser) {
                Employee employee = new Employee(
                        Integer.parseInt(csvRecord.get("Index")),
                        csvRecord.get("Height"),
                        csvRecord.get("Weight")
                );
                
               
//                calculations for demo
                int height = Integer.parseInt(csvRecord.get("Height"));
                int weight = Integer.parseInt(csvRecord.get("Weight"));
                int total = height + weight;
                double avg = total / 2.0;
                double percentage = (total / 200.0) * 100; // assuming max 100 each
                String result = (percentage >= 40) ? "Pass" : "Fail";
                
                // ✅ Set back into employee
                employee.setTotal(total);
                employee.setAverage(avg);
                employee.setPercentage(percentage);
                employee.setResult(result);
                
                
                
                
                employees.add(employee);
            }

            return employees;

        } catch (IOException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }
    
    
    
    public List<Employee> getAllEmployee() {
        return repo.findAll();
    }
    
    
    
}

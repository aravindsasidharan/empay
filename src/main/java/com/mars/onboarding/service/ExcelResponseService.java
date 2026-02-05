package com.mars.onboarding.service;

import com.mars.onboarding.entity.MerchantOnboarding;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class ExcelResponseService {

    public void generateResponseFile(List<MerchantOnboarding> records, String path, String originalName) {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Response");

            
            Row header = sheet.createRow(0);
            String[] columns = {"MID", "TID", "Action Code", "City", "MCC", "Status", "Failure Reason"};
            
            for (int i = 0; i < columns.length; i++) {
                Cell cell = header.createCell(i);
                cell.setCellValue(columns[i]);
                CellStyle style = workbook.createCellStyle();
                Font font = workbook.createFont();
                font.setBold(true);
                style.setFont(font);
                cell.setCellStyle(style);
            }

       
            int rowIdx = 1;
            for (MerchantOnboarding r : records) {
                Row row = sheet.createRow(rowIdx++);
             
                row.createCell(0).setCellValue(r.getMid());
                row.createCell(1).setCellValue(r.getTid());
                row.createCell(2).setCellValue(r.getActionCode());
                row.createCell(3).setCellValue(r.getCity());
                row.createCell(4).setCellValue(r.getMcc());
                row.createCell(5).setCellValue(r.getStatus()); 
                row.createCell(6).setCellValue(r.getFailureReason()); 
            }

          
            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

           
            String outputFileName = path + "/" + originalName.replace(".csv", "_RESPONSE.xlsx");
            try (FileOutputStream fos = new FileOutputStream(outputFileName)) {
                workbook.write(fos);
            }
            
            System.out.println("Generated Response File: " + outputFileName);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
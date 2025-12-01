package com.automation.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExcelReader {

    public static List<Map<String, String>> readTestData(String filePath, String sheetName) {
        List<Map<String, String>> testData = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                System.err.println("Sheet '" + sheetName + "' not found in Excel file");
                return testData;
            }

            Row headerRow = sheet.getRow(0);
            int columnCount = headerRow.getLastCellNum();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Map<String, String> rowData = new HashMap<>();

                for (int j = 0; j < columnCount; j++) {
                    Cell headerCell = headerRow.getCell(j);
                    Cell dataCell = row.getCell(j);

                    String header = (headerCell != null) ? getCellValueAsString(headerCell) : "Column" + j;
                    String value = (dataCell != null) ? getCellValueAsString(dataCell) : "";

                    rowData.put(header, value);
                }
                testData.add(rowData);
            }

        } catch (IOException e) {
            System.err.println("Error reading Excel file: " + e.getMessage());
            e.printStackTrace();
        }

        return testData;
    }

    private static String getCellValueAsString(Cell cell) {
        if (cell == null) return "";

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    // Remove decimal if it's .0
                    double num = cell.getNumericCellValue();
                    if (num == Math.floor(num)) {
                        return String.valueOf((int) num);
                    } else {
                        return String.valueOf(num);
                    }
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            case BLANK:
                return "";
            default:
                return "";
        }
    }

    // Test method to verify Excel reading
    public static void main(String[] args) {
        String filePath = "src/main/resources/testdata/testdata.xlsx";
        String sheetName = "LoginData";

        System.out.println("Reading Excel file: " + filePath);

        List<Map<String, String>> data = readTestData(filePath, sheetName);

        if (data.isEmpty()) {
            System.out.println("No data found or file doesn't exist.");
            System.out.println("Creating sample Excel file...");
            createSampleExcelFile();

            // Try reading again
            data = readTestData(filePath, sheetName);
        }

        System.out.println("Total rows read: " + data.size());
        for (Map<String, String> row : data) {
            System.out.println(row);
        }
    }

    // Method to create sample Excel file if it doesn't exist
    public static void createSampleExcelFile() {
        try {
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("LoginData");

            // Create header
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("username");
            header.createCell(1).setCellValue("password");
            header.createCell(2).setCellValue("expected_result");

            // Create data rows
            String[][] testData = {
                    {"standard_user", "secret_sauce", "success"},
                    {"locked_out_user", "secret_sauce", "locked_out"},
                    {"problem_user", "secret_sauce", "success"},
                    {"performance_glitch_user", "secret_sauce", "success"}
            };

            for (int i = 0; i < testData.length; i++) {
                Row row = sheet.createRow(i + 1);
                for (int j = 0; j < testData[i].length; j++) {
                    row.createCell(j).setCellValue(testData[i][j]);
                }
            }

            // Save file
            java.io.FileOutputStream fos = new java.io.FileOutputStream("src/main/resources/testdata/testdata.xlsx");
            workbook.write(fos);
            fos.close();
            workbook.close();

            System.out.println("Sample Excel file created: src/main/resources/testdata/testdata.xlsx");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
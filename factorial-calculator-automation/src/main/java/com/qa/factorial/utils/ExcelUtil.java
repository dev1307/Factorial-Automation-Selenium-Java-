package com.qa.factorial.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

    public static Object[][] getExcelData(
            String filePath, String sheetName) {

        List<Object[]> dataList = new ArrayList<>();

        System.out.println(
            "Excel read START: " + filePath + " | Sheet: " + sheetName
        );

        try (FileInputStream file = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(file)) {

            Sheet sheet = workbook.getSheet(sheetName);

            if (sheet == null) {
                throw new IllegalArgumentException(
                    "Sheet not found: " + sheetName
                );
            }

            DataFormatter formatter = new DataFormatter();
            int lastRowNum = sheet.getLastRowNum();

            System.out.println(
                "Last recorded Excel row: " + (lastRowNum + 1)
            );

            // Start at index 1 to skip the header.
            for (int i = 1; i <= lastRowNum; i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                String input =
                    formatter.formatCellValue(row.getCell(0));

                String expected =
                    formatter.formatCellValue(row.getCell(1));

                // Ignore completely empty rows.
                if (input.isBlank() && expected.isBlank()) {
                    continue;
                }

                // Blank input is allowed; missing expected output is not.
                if (expected.isBlank()) {
                    throw new IllegalArgumentException(
                        "Missing expected output at Excel row " + (i + 1)
                    );
                }

                dataList.add(new Object[] {input, expected});

                System.out.printf(
                    "Added Excel row %d: input='%s', expected='%s'%n",
                    i + 1, input, expected
                );
            }

        } catch (IOException e) {
            throw new RuntimeException(
                "Unable to read Excel file: " + filePath, e
            );
        }

        System.out.println(
            "Excel read END: total test cases = " + dataList.size()
        );

        return dataList.toArray(new Object[0][]);
    }
}
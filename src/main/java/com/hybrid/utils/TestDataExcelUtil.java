package com.hybrid.utils;


import com.hybrid.exception.TestExecutionException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class TestDataExcelUtil {

    public static synchronized List<Map<Object, Object>> getData(String filePath, String sheetName) {
        List<Map<Object, Object>> allData = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            int lastRowNum = sheet.getLastRowNum();

            List<String> headers = new ArrayList<>();

            for (int i = 0; i <= lastRowNum; i++) {
                Row row = sheet.getRow(i);

                // Skip completely blank rows
                if (row == null || isRowEmpty(row)) {
                    headers.clear(); // reset headers for next section
                    continue;
                }

                // Identify header row (first non-empty after a blank row)
                if (headers.isEmpty()) {
                    headers = getHeaders(row);
                    continue;
                }

                // Process data row
                Map<Object, Object> rowData = new LinkedHashMap<>();
                for (int j = 0; j < headers.size(); j++) {
                    Cell cell = row.getCell(j, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    rowData.put(headers.get(j), getCellValue(cell));
                }

                // Add only if ExecutionFlag = "Yes"
                Object execFlag = rowData.get("ExecutionFlag");
                if (execFlag != null && execFlag.toString().equalsIgnoreCase("Yes")) {
                    allData.add(rowData);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return allData;
    }

    private static List<String> getHeaders(Row headerRow) {
        List<String> headers = new ArrayList<>();
        for (Cell cell : headerRow) {
            headers.add(getCellValue(cell));
        }
        return headers;
    }

    private static boolean isRowEmpty(Row row) {
        for (Cell cell : row) {
            if (cell != null && cell.getCellType() != CellType.BLANK
                    && !getCellValue(cell).trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private static String getCellValue(Cell cell) {
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell);
    }


}

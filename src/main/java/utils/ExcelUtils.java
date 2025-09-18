package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtils {

 //   public static List<String[]> getExcelData(String filePath, String sheetName) {
//        List<String[]> data = new ArrayList<>();
//        try {
//            FileInputStream fis = new FileInputStream(filePath);
//            Workbook workbook = new XSSFWorkbook(fis);
//            Sheet sheet = workbook.getSheet(sheetName);
//
//            for (int i = 1; i <= sheet.getLastRowNum(); i++) { // skip header
//                Row row = sheet.getRow(i);
//                String username = row.getCell(0).getStringCellValue();
//                String password = row.getCell(1).getStringCellValue();
//                data.add(new String[]{username, password});
//            }
//
//            workbook.close();
//            fis.close();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return data;
        //   }

            public static List<String[]> getUsers(String filePath) {
                List<String[]> users = new ArrayList<>();

                try (FileInputStream fis = new FileInputStream(filePath);
                     Workbook workbook = new XSSFWorkbook(fis)) {

                    Sheet sheet = workbook.getSheetAt(0); // first sheet
                    for (int i = 1; i <= sheet.getLastRowNum(); i++) { // assuming first row is header
                        Row row = sheet.getRow(i);
                        if (row == null) continue;

                        Cell usernameCell = row.getCell(0);
                        Cell passwordCell = row.getCell(1);

                        String username = usernameCell != null ? usernameCell.getStringCellValue() : "";
                        String password = passwordCell != null ? passwordCell.getStringCellValue() : "";

                        users.add(new String[]{username, password});
                    }

                } catch (IOException e) {
                    e.printStackTrace();
                }

                return users;
            }
        }




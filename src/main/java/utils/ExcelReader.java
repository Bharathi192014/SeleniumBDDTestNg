package utils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {
    public static List<String[]> getUsers(String filePath) {
        List<String[]> users = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0);
            for (int i = 1; i <= sheet.getLastRowNum(); i++) { // skip header row
                Row row = sheet.getRow(i);
                if (row == null) continue;
                Cell userCell = row.getCell(0);
                Cell passCell = row.getCell(1);
                String username = userCell.getStringCellValue();
                String password = passCell.getStringCellValue();
                users.add(new String[]{username, password});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return users;
    }
}

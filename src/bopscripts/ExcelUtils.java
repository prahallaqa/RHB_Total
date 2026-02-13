package bopscripts;



import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {
    public static Object[] readLoginData(String filePath) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0); // Get the first sheet
        
        // Assuming the data is in the first row, first two columns
        Row row = sheet.getRow(0); // Get the first row
        
        String username = row.getCell(0).getStringCellValue();
        String password = row.getCell(1).getStringCellValue();
        
        workbook.close();
        fis.close();
        
        return new Object[]{username, password};
    }
}

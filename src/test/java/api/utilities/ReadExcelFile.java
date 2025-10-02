package api.utilities;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;

public class ReadExcelFile {

    public static FileInputStream inputStream;
    public static Workbook workbook;
    public static XSSFSheet excelSheet;
    public static XSSFRow row;
    public static XSSFCell cell;

    public static String getCellData (String fileName, String sheetName, int rowNo, int cellNo) {
        try {
            inputStream = new FileInputStream(fileName);
            workbook = new XSSFWorkbook(inputStream);
            excelSheet = (XSSFSheet) workbook.getSheet(sheetName);
            cell = excelSheet.getRow(rowNo).getCell(cellNo);
            workbook.close();

            return cell.getStringCellValue();
        } catch (Exception e) {
            return "";
        }
    }

    public static int getRowCount(String fileName, String sheetName) {
        try {
            inputStream = new FileInputStream(fileName);
            workbook = new XSSFWorkbook(inputStream);
            excelSheet = (XSSFSheet) workbook.getSheet(sheetName);
            int totalRowCount = excelSheet.getLastRowNum()+1;
            workbook.close();

            return totalRowCount;
        } catch (Exception e) {
            return 0;
        }
    }

    public static int getColCount(String fileName, String sheetName) {
        try {
            inputStream = new FileInputStream(fileName);
            workbook = new XSSFWorkbook(inputStream);
            excelSheet = (XSSFSheet) workbook.getSheet(sheetName);
            int totalColCount = excelSheet.getRow(0).getLastCellNum();
            workbook.close();

            return totalColCount;
        } catch (Exception e) {
            return 0;
        }
    }
}

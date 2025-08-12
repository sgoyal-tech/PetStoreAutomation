package api.utilities;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class XLUtility {
    public FileInputStream fis;
    public FileOutputStream fos;
    public XSSFWorkbook wBook;
    public XSSFSheet sheet;
    public XSSFRow row;
    public XSSFCell cell;
    public CellStyle style;
    String path;

    public XLUtility(String path) {
        this.path = path;
    }

    // This class is intended to provide utility methods for handling Excel files.
    // Currently, it is empty and can be implemented later as needed.

    // Example methods could include:
    // - Reading data from an Excel file
    // - Writing data to an Excel file
    // - Formatting cells in an Excel file
    // - Handling different Excel file formats (e.g., .xls, .xlsx)

    // Placeholder for future implementation
    public int getRowCount(String sheetName) throws IOException {
         // Implementation goes here
        fis = new FileInputStream(path);
        wBook = new XSSFWorkbook(fis);
        sheet = wBook.getSheet(sheetName);
        int rowCount = sheet.getLastRowNum();
        wBook.close();
        fis.close();
        return rowCount;

     }
    public int getCellCount(String sheetName, int rowNum) throws IOException {
        // Implementation goes here
        fis = new FileInputStream(path);
        wBook = new XSSFWorkbook(fis);
        sheet = wBook.getSheet(sheetName);
        row = sheet.getRow(rowNum);
        int cellCount = row.getLastCellNum();
        wBook.close();
        fis.close();
        return cellCount;

    }
     public String getCellData(String sheetName, int rowNum, int colNum) throws IOException {
         // Implementation goes here
         fis = new FileInputStream(path);
         wBook = new XSSFWorkbook(fis);
         sheet = wBook.getSheet(sheetName);
         row = sheet.getRow(rowNum);
         cell = row.getCell(colNum);
         DataFormatter dataFormatter = new DataFormatter();
         String cellData;
         try {
             cellData = dataFormatter.formatCellValue(cell);
         }catch (Exception e) {
             cellData = "";
         }
         wBook.close();
         fis.close();
         return cellData;
     }
     public void setcelldata(String sheetName, int rowNum, int colNum, String data) throws IOException {
         // Implementation goes here
         //fis = new FileInputStream(path);
         File file = new File(path);
            if (!file.exists()) {
            //file.createNewFile();
                wBook = new XSSFWorkbook();
                fos = new FileOutputStream(path);
                wBook.write(fos);
                //sheet = workbook.createSheet(sheetName);
                //row = sheet.createRow(rowNum);
            }
        fis = new FileInputStream(path);
            wBook = new XSSFWorkbook();
            if (wBook.getSheetIndex(sheetName)==-1) {
                wBook.createSheet(sheetName);
                sheet = wBook.getSheet(sheetName);
                if (sheet.getRow(rowNum) == null)
                    sheet.createRow(rowNum);
                row = sheet.getRow(rowNum);
                cell = row.getCell(colNum);
                cell.setCellValue(data);
                fos = new FileOutputStream(path);
                wBook.write(fos);
                fos.close();
                wBook.close();
                fis.close();
            }
     }
    //     // Implementation goes here

     public void FillRedColor (String sheetName, int rowNum, int colNum) throws IOException {
         // This method is intended to fill a cell with red color.
         // Implementation goes here
         fis = new FileInputStream(path);
         wBook = new XSSFWorkbook(fis);
         sheet = wBook.getSheet(sheetName);
         row = sheet.getRow(rowNum);
         cell = row.getCell(colNum);
         style = wBook.createCellStyle();
         style.setFillForegroundColor((short) 10); // Example color index for red
         style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
         cell.setCellStyle(style);
         fos = new FileOutputStream(path);
         wBook.write(fos);
         fos.close();
         wBook.close();
         fis.close();
    //     // Implementation goes here
     }
    public void FillGreenColor (String sheetName, int rowNum, int colNum) throws IOException {
         // This method is intended to fill a cell with green color.
         // Implementation goes here
         fis = new FileInputStream(path);
         wBook = new XSSFWorkbook(fis);
         sheet = wBook.getSheet(sheetName);
         row = sheet.getRow(rowNum);
         cell = row.getCell(colNum);
         style = wBook.createCellStyle();
         style.setFillForegroundColor((short) 12); // Example color index for green
         style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
         cell.setCellStyle(style);
         fos = new FileOutputStream(path);
         wBook.write(fos);
         fos.close();
         wBook.close();
         fis.close();
    }

    // Note: The above methods are just examples and should be implemented as per the requirements.
    // For now, this class serves as a placeholder for future Excel utility methods.
}
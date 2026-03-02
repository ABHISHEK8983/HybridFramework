package utilities;

import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelUtility {
    public FileInputStream fis;
    public FileOutputStream fos;
    public XSSFWorkbook workbook;
    public XSSFSheet sheet;
    public XSSFCellStyle style;

    String path;
    public ExcelUtility(String path) {
        this.path=path;
    }
    public int getRowCount(String sheetName) throws IOException {
        fis=new FileInputStream(path);
        workbook=new XSSFWorkbook(fis);
        sheet=workbook.getSheet(sheetName);
        int rowCount=sheet.getLastRowNum();
        workbook.close();
        fis.close();
        return rowCount;
    }
    public int getCellCount(String sheetName,int rowNum) throws IOException {
        fis=new FileInputStream(path);
        workbook=new XSSFWorkbook(fis);
        sheet=workbook.getSheet(sheetName);
        int cellCount=sheet.getRow(rowNum).getLastCellNum();
        workbook.close();
        fis.close();
        return cellCount;
    }
    public String getCellData(String sheetName,int rowNum,int cellNum) throws IOException {

        fis=new FileInputStream(path);
        workbook=new XSSFWorkbook(fis);
        sheet=workbook.getSheet(sheetName);
        String cellData=sheet.getRow(rowNum).getCell(cellNum).getStringCellValue();
        workbook.close();
        fis.close();
        return cellData;
    }
    public void setCellData(String sheetName,int rowNum,int cellNum,String data) throws IOException {
        fis=new FileInputStream(path);
        workbook=new XSSFWorkbook(fis);
        sheet=workbook.getSheet(sheetName);
        sheet.getRow(rowNum).createCell(cellNum).setCellValue(data);
        style=workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        sheet.getRow(rowNum).getCell(cellNum).setCellStyle(style);
        workbook.write(fos);
        workbook.close();
        fis.close();
        fos.close();
    }




}

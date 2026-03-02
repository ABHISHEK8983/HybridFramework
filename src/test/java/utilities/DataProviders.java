package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders {

    @DataProvider(name="LoginData")
    public String [][] getData() throws IOException {
        String path=System.getProperty("user.dir")+"/testData/Book1.xlsx";
        ExcelUtility excelUtility = new ExcelUtility(path);
        int totalRows= excelUtility.getRowCount("Sheet1");
        int totalCells= excelUtility.getCellCount("Sheet1",1);
        String loginData[][]=new String[totalRows][totalCells];
        for(int i=1;i<=totalRows;i++){
            for(int j=0;j<totalCells;j++){
                loginData[i-1][j]=excelUtility.getCellData("Sheet1",i,j);
            }
        }
        return loginData;

    }
}

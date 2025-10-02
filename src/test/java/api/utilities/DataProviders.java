package api.utilities;

import org.testng.annotations.*;

public class DataProviders {

    @DataProvider(name="AllData")
    public String[][] AllDataProvider() {
        String fname = System.getProperty("user.dir") + "//TestData//TestData.xlsx";
        int rowCount = ReadExcelFile.getRowCount(fname, "Sheet1");
        int colCount = ReadExcelFile.getColCount(fname, "Sheet1");
        String userData [][] = new String[rowCount-1][colCount];
        System.out.println(rowCount + " - " + colCount);
        for (int i=1; i<rowCount; i++){
            for (int j=0; j<colCount; j++){
                userData[i-1][j] = ReadExcelFile.getCellData(fname, "Sheet1", i, j);
            }
        }
        return userData;
    }

        @DataProvider(name="UserDatsProvider")
    public String[] UserNameDataProvider () {
        String fname = System.getProperty("user.dir") + "/TestData/TestData.xlsx";
        int rowCount = ReadExcelFile.getRowCount(fname, "Sheet1");
        String userNameData[]= new String[rowCount -1];
            System.out.println(rowCount + " - " );
        for (int i =1; i<rowCount; i++){
            userNameData[i-1]=ReadExcelFile.getCellData(fname,"Sheet1", i, 1);
        }
        return userNameData;
    }
}

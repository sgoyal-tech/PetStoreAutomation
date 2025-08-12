package api.utilities;
import org.testng.annotations.DataProvider;

import java.io.IOException;

public class DataProviders  {
    // This class can be used to provide data for API tests, such as test cases, parameters, etc.
    // It can be implemented using various data sources like JSON files, databases, or hardcoded values.
    // Example methods can include:
    // - getTestData()
    // - getTestParameters()
    // - loadDataFromFile(String filePath)
    // - loadDataFromDatabase(String query)
@DataProvider(name = "Data")
    public String[][]  getAllData() throws IOException {
       String path = System.getProperty("user.dir") + "//testdata//userdata.xlsx";
       XLUtility xl = new XLUtility(path);
         int rowCount = xl.getRowCount("User");
        int colCount = xl.getCellCount("User", 1);
        String[][] data = new String[rowCount][colCount];

        for (int i = 1; i <= rowCount; i++) {
            for (int j = 0; j < colCount; j++) {
                data[i - 1][j] = xl.getCellData("User", i, j);
            }
        }
        return data;
    }
    @DataProvider(name = "UserNames")
    public String[] getUserNames() throws IOException {
        String path = System.getProperty("user.dir") + "//testdata//userdata.xlsx";
        XLUtility xl = new XLUtility(path);
        int rowCount = xl.getRowCount("User");
        String [] userNames = new String[rowCount];
        for (int i = 1; i <= rowCount; i++) {
            userNames[i - 1] = xl.getCellData("User", i, 1); // Assuming usernames are in the first column
        }
        return userNames;
    }
}

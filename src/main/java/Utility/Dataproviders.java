package Utility;



import org.testng.annotations.DataProvider;

public class Dataproviders {
	
    @DataProvider(name = "loginData")
    public Object[][] loginData() throws Exception {

        String path = System.getProperty("user.dir")
                + "\\Testdata\\Data.xlsx";
       // String path = System.getProperty("C:/Ecplise workspace/CareIQ_Automation/src\src\test\resources\testdata\Data.xlsx");
        Object[][] data = ExcelUtility.getExcelData(
            path, "Logindata"
        );

        return data;
    }
}




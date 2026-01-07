package FaceBook_DDT_testing;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest {
	WebDriver driver;

	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	// by using excel file
	@DataProvider(name = "loginData")
	public Object[][] getData() throws Exception {
		FileInputStream fis = new FileInputStream("./src/test/java/facebookDDT_data.xlsx");
		Workbook wb = new XSSFWorkbook(fis);
		Sheet sh = wb.getSheet("data");

		int rowCount = sh.getPhysicalNumberOfRows();
		int cellCount = sh.getRow(0).getLastCellNum();

		Object[][] data = new Object[rowCount - 1][cellCount];

		for (int i = 1; i < rowCount; i++) { // skip header
			Row row = sh.getRow(i);
			for (int j = 0; j < cellCount; j++) {
				String value = "";
				if (row != null) {
					if (j < row.getLastCellNum()) {
						Cell cell = row.getCell(j);
						if (cell != null) {
							value = cell.toString();
						}
					}
				}
				data[i - 1][j] = value;
			}
		}
		wb.close();
		return data;
	}

	// By dataProvider

//	@DataProvider(name = "loginData")
//	public Object[][] getData() {
//	    return new Object[][] {
//	        {"valid_user@gmail.com", "validpass123"},
//	        {"invalid_user@gmail.com", "wrongpass"},
//	        {"", "nopass"},
//	        {"test@example.com", ""}
//	    };//
//	}

	@Test(dataProvider = "loginData")
	public void testLogin(String username, String passward) {
		LoginPage LP = new LoginPage(driver);
		LP.login(username, passward);

		if (LP.isLoginSuccessful()) {
			System.out.println("Login Passed for: " + username);
		} else {
			System.out.println("Login Failed for: " + username);
		}

		Assert.assertTrue(LP.isLoginSuccessful(), "Login failed for: " + username);
	}

	@AfterMethod
	public void teardown() {
		driver.quit();
	}
}

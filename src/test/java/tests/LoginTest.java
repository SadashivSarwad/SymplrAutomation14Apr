package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Base.BaseTest;
import keywords.ActionKeywords;
import utils.ExcelUtils;

public class LoginTest extends BaseTest {

	
	@Test
	public void loginTest( ) {
		String excelPath = "src/test/resources/testData.xlsx";

        String username = ExcelUtils.getCellData(excelPath, "LoginData", 2, 4);
        String password = ExcelUtils.getCellData(excelPath, "LoginData", 3, 4);
        
        driver.findElement(By.id("UserName")).sendKeys(username);
        driver.findElement(By.id("btnNext")).click();
        driver.findElement(By.id("Password")).sendKeys(password);
        driver.findElement(By.id("btnSignin")).click();
	}
	
}

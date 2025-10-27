package assignmentTestcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import utility.DataUtils;

public class Assignment2 extends BaseTest {
	
	@Test(dataProviderClass = DataUtils.class,dataProvider = "login")
	public void orangeHRMTest(String username,String password) throws InterruptedException {
		driver.get("https://practicetestautomation.com/practice-test-login/");
		WebElement uname = driver.findElement(By.name("username"));
		WebElement pswd = driver.findElement(By.name("password"));
		WebElement login = driver.findElement(By.id("submit"));
		uname.sendKeys(username);
		pswd.sendKeys(password);
		login.click();	
	}
	
	
}

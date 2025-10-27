package assignmentTestcases;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base.BaseTest;

public class Assignment4 extends BaseTest{
/*
 * 	
Launch Browser -> 
https://www.moneycontrol.com -> 
read any table data and print the table values in console
 (but not the entire table as gettext)
Use Xpath axis for table navigation locators.
 */
	
	@Test
	public void guru99() throws InterruptedException {
		driver.get("https://www.moneycontrol.com/");
		//driver.findElement(By.linkText("moneycontrol.com")).click();
		Thread.sleep(3000);
		List<WebElement> rows = driver.findElements(By.xpath("//div[@id='in_maNSE']/table/tbody/tr"));
		
		for(int i=1;i<=rows.size();i++) {
			WebElement ithRow = driver.findElement(By.xpath("//div[@id='in_maNSE']/table/tbody/tr["+i+"]"));
			String company = ithRow.findElement(By.xpath("child::td[1]/a")).getText();
			String price = ithRow.findElement(By.xpath("child::td[2]/b")).getText();
			String change = ithRow.findElement(By.xpath("child::td[3]")).getText();
			String value = ithRow.findElement(By.xpath("child::td[4]")).getText();
			System.out.print(company + " | " + price + " | " +change + " | " + value);
			System.out.println();
		}
		
		
	}
	}

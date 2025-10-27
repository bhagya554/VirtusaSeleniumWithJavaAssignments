package assignmentTestcases;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import base.BaseTest;

public class Assignment1 extends BaseTest{
	
	@Test
	public void amazonTest() throws InterruptedException {
		driver.get("https://www.amazon.in/");
		WebElement category = driver.findElement(By.id("searchDropdownBox"));
		Select categoryDrop = new  Select(category);
		categoryDrop.selectByValue("search-alias=electronics");
		WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
		searchBox.sendKeys(assignment.getProperty("electronics"));
		driver.findElement(By.id("nav-search-submit-button")).click();
		Thread.sleep(5000);
		List<WebElement> searchResult = driver.findElements(By.xpath("//div[@class='a-section a-spacing-small a-spacing-top-small']/div[@data-cy='title-recipe']/a/h2/span"));
		for(WebElement ele:searchResult) {
			System.out.println(ele.getText()+"\n");
		}
	
	}

	
}

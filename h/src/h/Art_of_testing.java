package h;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class Art_of_testing {
	public WebDriver driver;
  @BeforeTest
   public void beforeTest() {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://artoftesting.com/sampleSiteForSelenium");
	  }
  @Test
  public void f() {
	  JavascriptExecutor js = (JavascriptExecutor) driver;
	  js.executeScript("window.scrollBy(0,350)", "");
	  driver.findElement(By.xpath("//*[@id='fname']")).sendKeys("Bhargavi");
	  driver.findElement(By.xpath("//*[@id='fname']")).clear();
	  driver.findElement(By.xpath("//*[@id='idOfButton']")).click();
	  driver.findElement(By.xpath("//*[@id='female']")).click();
	  driver.findElement(By.xpath("//*[@class='Automation']")).click();
	  driver.findElement(By.xpath("//*[@class='Performance']")).click();
	  driver.findElement(By.xpath("//*[@id='performance']")).click();
  }
 

  @AfterTest
  public void afterTest() {
  }

}

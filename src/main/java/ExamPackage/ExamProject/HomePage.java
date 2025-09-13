package ExamPackage.ExamProject;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage 

{
	WebDriver driver ;
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)) ; 

	@FindBy (xpath = "//a[@class='search search-icon']")
	WebElement searchfield ;
	
	@FindBy (xpath="(//form/input[@type='search'])[3]")
	WebElement typesearch ;
	
	
	public void searchfield()
	
	{
		wait.until(ExpectedConditions.visibilityOfAllElements(searchfield)) ;
		searchfield.click();
	}
	
	public void TypeSearch()
	
	{
		wait.until(ExpectedConditions.visibilityOfAllElements(typesearch)) ;
		typesearch.sendKeys("Shoe"+Keys.ENTER);
	}
	
	
	
	public HomePage(WebDriver driver)
	
	{
		PageFactory.initElements(driver, this);
	}
	
}

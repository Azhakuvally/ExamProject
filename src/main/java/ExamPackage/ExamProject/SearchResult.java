package ExamPackage.ExamProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResult 

{
	WebDriver driver ;
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)) ; 

	
	@FindBy (xpath = "//div[@class='image-tags ng-scope']/a[@class='product-card-anchor']")
	List<WebElement> searchresults ;
	
	
	public void Searchresults()
	
	{
		wait.until(ExpectedConditions.visibilityOfAllElements(searchresults)) ;
		searchresults.get(0).click();
	}
	
public SearchResult(WebDriver driver)
	
	{
		PageFactory.initElements(driver, this);
	}

}

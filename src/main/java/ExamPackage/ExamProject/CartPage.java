package ExamPackage.ExamProject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage 

{
	WebDriver driver ;
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)) ; 

	
	@FindBy(xpath="(//button[@class=' btn  btn-primary '])[1]")
	
	WebElement proceed ;
	
	
	public void Proceedtochecout()
	
	{
		wait.until(ExpectedConditions.visibilityOfAllElements(proceed)) ;

		proceed.click();
	}
	
	public CartPage(WebDriver driver)
	
	{
		PageFactory.initElements(driver, this) ;
	}

}

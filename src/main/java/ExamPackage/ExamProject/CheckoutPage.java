package ExamPackage.ExamProject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage 
{
	WebDriver driver ;
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)) ; 


	@FindBy(xpath="//h3[.='Checkout']")
	
	WebElement Checkout ;
	
	@FindBy(xpath="//input[@label='Your mobile number']")
	
	WebElement mobNum ;
	
	@FindBy(xpath="//button[@class=' btn  btn-primary ']")

	WebElement Continue ;
	
	
	public void Mobile()
	
	{
		
		wait.until(ExpectedConditions.visibilityOfAllElements(Checkout)) ;

		wait.until(ExpectedConditions.visibilityOfAllElements(mobNum)) ;
		mobNum.sendKeys("8301063992");
		
		
	}
	
	
	public void Continue()
	
	{
		wait.until(ExpectedConditions.visibilityOfAllElements(Continue)) ;
		Continue.click();
	}
	
	
	public CheckoutPage(WebDriver driver)
	
	{
		PageFactory.initElements(driver, this) ; 
	}
}

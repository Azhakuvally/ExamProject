package ExamPackage.ExamProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage 

{
	WebDriver driver ;
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)) ; 


	@FindBy(xpath="(//span[.='Delivery ']/parent::div/child::span)[2]")
	WebElement pincode ;
	
	@FindBy(xpath="//input[@class='css-kvtl1n']")
	WebElement EnterPin ;
	
	@FindBy (xpath = "//button[@type='submit']")
	WebElement Checkpin ;
	
	@FindBy(xpath="//button[.='ADD TO CART']")
	WebElement Addtocart ;
	
	@FindBy(xpath="(//div[.='Select a size'])[3]")
	WebElement selectsize ;
	
	
	@FindBy(xpath ="//div[@class='css-14phr1y']/div")
	List <WebElement> dropdownlist ;
	
	@FindBy(xpath="//div[@class='css-10nrz0k']")
	WebElement viewcart ;
	
	public void pincode()
	
	{
		wait.until(ExpectedConditions.visibilityOf(pincode)) ; 
		pincode.click();
	}
	
	
public void EnterPin()
	
	{
	wait.until(ExpectedConditions.visibilityOf(EnterPin)) ; 
	EnterPin.sendKeys("560010");
	}


public void Checkpin()

{
	wait.until(ExpectedConditions.visibilityOf(Checkpin)) ; 
	Checkpin.click();
}



public void Selectsize()

{
	wait.until(ExpectedConditions.visibilityOf(selectsize)) ;
	selectsize.click();
	
	
}

public void dropdown()

{
	wait.until(ExpectedConditions.visibilityOfAllElements(dropdownlist)) ;
	dropdownlist.get(0).click();
}

public void Addtocart()

{
	wait.until(ExpectedConditions.visibilityOfAllElements(Addtocart)) ;
	Addtocart.click();
}

public void viewcart()

{
	
	wait.until(ExpectedConditions.visibilityOfAllElements(viewcart)) ;
	viewcart.click();
}
	

public ProductPage(WebDriver driver)

{
	PageFactory.initElements(driver, this) ;
}
	
}

package ExamPackage.ExamProject;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestCase1 



{
	WebDriver driver ;
	
		
	@Test
	
	public void test1() throws InterruptedException
	
	{
		SoftAssert s1 = new SoftAssert() ;
		
		
		driver = new ChromeDriver() ;
		
		driver.get("https://www.hopscotch.in/");
		
		s1.assertEquals("Kids Wear | Buy Kids Clothes Online in India",driver.getTitle(),"WebPage not loaded") ;
		
		driver.manage().window().maximize() ;
		
		
		
		
		
		HomePage h1 = new HomePage(driver) ;
		
		h1.searchfield() ;
		h1.TypeSearch() ;
		
		SearchResult sr = new SearchResult(driver) ;
		sr.Searchresults() ;
		
		s1.assertFalse(sr.searchresults.isEmpty(),"No search results") ;
		
		 Set <String> set1 = driver.getWindowHandles() ;
		 
		  Iterator <String> i1 = set1.iterator() ;
		  
		  String parent = i1.next() ;
		  
		  String child = i1.next() ;
		  
		  driver.switchTo().window(child) ;
		
		ProductPage pp = new ProductPage(driver) ;
		
		s1.assertTrue(driver.getTitle().contains("Shoe"),"Product Page is not visible") ;
		
		Thread.sleep(2000 ) ;
		
        pp.pincode() ;
		
		pp.EnterPin() ;
		
		pp.Checkpin() ;
		
		Thread.sleep(2000 ) ;
		
		
		
		pp.Selectsize() ;
		
		pp.dropdown() ;
		
		s1.assertTrue(pp.Addtocart.isEnabled()) ;
		
		pp.Addtocart() ;
		
		
		
		pp.viewcart() ;
		
		
		
		CartPage cp = new CartPage(driver) ;
		
		s1.assertTrue(cp.proceed.isDisplayed()) ;
		
		cp.Proceedtochecout() ;
		
		CheckoutPage ck = new CheckoutPage(driver) ;
		
		//s1.assertEquals(true, ck.Checkout.isDisplayed()) ;
		
		ck.Mobile() ;
		ck.Continue() ;
		
		s1.assertAll() ;
		
	
		
		
	}
}

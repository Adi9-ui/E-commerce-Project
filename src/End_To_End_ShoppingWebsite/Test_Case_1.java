package End_To_End_ShoppingWebsite;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;



public class Test_Case_1 {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver(); 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.myntra.com/");
		driver.manage().window().maximize();
		
		WebElement men_MenuOption = driver.findElement(
				By.xpath("//header[@id=\"desktop-header-cnt\"]//a[text()='Men']"));
		
		Actions act =new Actions(driver);
		act.moveToElement(men_MenuOption).perform();
		
		driver.findElement(By.linkText("Sweatshirts")).click();
		
		//click on the first product
		driver.findElement(By.xpath("//img[@class=\"img-responsive\"]")).click();
		
		//switch to the  opened browser tab
		String window2 = new ArrayList<String>(driver.getWindowHandles()).get(1);
		driver.switchTo().window(window2);
		
		String productTittle = driver.findElement(By.className("pdp-title")).getText();
		System.out.println(productTittle);
		  
	    String productName = driver.findElement(By.className("pdp-name")).getText();
	    System.out.println(productName);
		  
		String productPrice = driver.findElement(By.className("pdp-price")).getText();
		//System.out.println(productPrice);
		productPrice = productPrice.replaceAll("[^0-9]", "");
	    System.out.println(productPrice); 
		  
	    List<WebElement> buttons_Size = driver.findElements(By.className("size-buttons-size-button"));
		  
	    String productSize = "";
		 for(WebElement button:buttons_Size) {
			   button.click();
			   productSize = button.getText();
			   break; 
		   }
		  System.out.println(productSize);
		   
	     driver.findElement(By.xpath("//div[text()='ADD TO BAG']")).click();
		 driver.findElement(By.xpath("//span[text()='GO TO BAG']")).click();
		   
		   //cart validations
		 
		   String cart_productBrand = driver.findElement(By.className("itemContainer-base-brand")).getText();
		       //System.out.println(cart_productBrand); 
		   if(cart_productBrand.contentEquals(productTittle))
		       System.out.println("product Brand information is matching, Test passed");
		   
		   String cart_productName = driver.findElement(By.className("itemContainer-base-itemLink")).getText();
		      // System.out.println(cart_productName); 
		   if(cart_productName.contentEquals(productName))
		       System.out.println("product Name information is matching, Test passed"); 
		    
		   String cart_productSize = driver.findElement(By.className("itemComponents-base-size")).getText();
		      // System.out.println(cart_productSize);
		   cart_productSize= cart_productSize.replace("Size: ", "");   
		       //System.out.println(cart_productSize); 
		   if(cart_productSize.contentEquals(productSize))
			   System.out.println("product Size information is matching, Test passed"); 
		       
		    String cart_productQuantity = driver.findElement(By.className("itemComponents-base-quantity")).getText();
		       //System.out.println(cart_productQuantity); 
		       cart_productQuantity = cart_productQuantity.replace("Qty: ", "") ; 
		       //System.out.println(cart_productQuantity);
		    if(cart_productQuantity.contentEquals("1"))
			   System.out.println("product Quantity information is matching, Test passed");
		       
		    String cart_productPrice = driver.findElement(By.className("itemComponents-base-price")).getText();
		       //System.out.println(cart_productPrice);
		    cart_productPrice = cart_productPrice.replaceAll("[^0-9]", "");
			  // System.out.println(productPrice);   
		    if(cart_productPrice.contentEquals(productPrice)) 
	           System.out.println("product Price information is matching, Test passed");    
			   
			   
		  driver.quit();
	  

	}  

}

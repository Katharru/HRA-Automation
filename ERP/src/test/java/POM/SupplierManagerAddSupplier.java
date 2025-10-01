package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SupplierManagerAddSupplier {

	
	
	
		public WebDriver driver;
		 
	    public  SupplierManagerAddSupplier(WebDriver driver)
	    {
	     this.driver=driver;
	   	 PageFactory.initElements(driver, this);	
	    }
	    
	    @FindBy(xpath = "//input[@formcontrolname=\"username\"]")
	      WebElement Username;
	      
	      @FindBy(xpath = "//input[@formcontrolname=\"password\"]")
	      WebElement Password;
	      
	      @FindBy(xpath = "//button[text()='Login']")
	      WebElement lOgin;
	      @FindBy(xpath = "//a[@href='/supplier']")
	      WebElement ClickSupplierManager;
	      
	      @FindBy(xpath = "//a[text()='Add Supplier']")
	      WebElement AddSupplier;
	      
	      @FindBy(xpath = "//input[@name=\"name\"]")
	      WebElement EnterName;
	      @FindBy(xpath = "//input[@type='email']")
	      WebElement EnterEmial;
	      
	      @FindBy(xpath = "//input[@name=\"phone\"]")
	      WebElement EnterPhone;
	      @FindBy(xpath = "//input[@name=\"address\"]")
	      WebElement EnterAdress;
	      @FindBy(xpath = "//button[text()='Submit']")
	      WebElement Button;
	      
	      public void Username(String user)
	      {      
	    	  Username.sendKeys(user);
	      }
	      public void Pass(String Pass)
	      {      
	    	  Password.sendKeys(Pass);
	      }
	      public void Button()
	      {      
	    	  lOgin .click();
	      }
	      public void Suppier()
	      {      
	    	  ClickSupplierManager .click();
	      }
	      public void ClickAddSupplier()
	      {      
	    	  AddSupplier .click();
	      }
	      public void Name(String EnterNamee)
	      {      
	    	  EnterName.sendKeys(EnterNamee);
	      }
	    
	      public void EnterrEmail(String Emaail)
	      {      
	    	  EnterEmial.sendKeys(Emaail);
	      }
	      public void EnterPhone(String Phone)
	      {      
	    	  EnterPhone.sendKeys(Phone);
	      }
	      
	      public void EnterAdress(String Adress)
	      {      
	    	  EnterAdress.sendKeys(Adress);
	      }
	      public void ClickSiubmit()
	      {      
	    	  Button.click();
	      }
	      public  String checkUrl()
	      {
	   	
	     	return   driver.getCurrentUrl();
	      } 
	      
}

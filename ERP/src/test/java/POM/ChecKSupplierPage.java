package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ChecKSupplierPage {
	public WebDriver driver;
	 
    public  ChecKSupplierPage(WebDriver driver)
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
      
      @FindBy(xpath = "//a[text()='Suppliers']")
      WebElement ClickSupplier;
      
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
      public void SupplierManager()
      {      
    	  ClickSupplierManager .click();
      }
      public void Suppier()
      {      
    	  ClickSupplier .click();
      }
}

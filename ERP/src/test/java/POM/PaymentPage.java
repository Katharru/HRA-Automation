package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class PaymentPage {
	public WebDriver driver;
	  public  PaymentPage(WebDriver driver)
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
	  
      @FindBy(xpath = "//a[text()='Payments']")
      WebElement PaymentClick;
	  
      @FindBy(xpath = "//input[@name='supplierInvoiceId'] ")
      WebElement SupplierInvoiceID;
      
      @FindBy(xpath = "//input[@type='date']")
      WebElement Date;
      
      @FindBy(xpath = " //input[@name=\"amount\"]")
      WebElement Amount;
      
      @FindBy(xpath = "//select[@name='paymentMethod']")
      WebElement paymentMethod;
     
      @FindBy(xpath = "//button[@type=\"submit\"]")
      WebElement Submit;
    //button[@type="submit"]
      public void SubmitClick()
      {      
    	  Submit.click();
      }
      public void PaymentSelect(String Pay)
      {      
    	  Select s=new Select(paymentMethod);
    	  s.selectByVisibleText(Pay);
      }
   
      public void EnterAmount(String Amountt)
      {      
    	  Amount.sendKeys(Amountt);
      }
   
      public void EnterDate(String DateD)
      {      
    	  Date.sendKeys(DateD);
      }
      
      public void SupplierID(String ID)
      {      
    	  SupplierInvoiceID.sendKeys(ID);
      }
      public void Username (String Use)
      {      
    	  Username.sendKeys(Use);
      }
      public void PaymentClickk()
      {      
    	  PaymentClick.click();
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
}

package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class InvoicePage {
	public WebDriver driver;
	 
    public  InvoicePage(WebDriver driver)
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
      @FindBy(xpath = " //a[text()='Invoice']") 
      WebElement ClickInvoive;
      @FindBy(xpath = " //input[@name='purchaseOrderId']") 
      WebElement PerchaceID;
      @FindBy(xpath = " //input[@name='supplierId']") 
      WebElement SupplierID ;
      @FindBy(xpath = "  //input[@name='invoiceNumber']") 
      WebElement InvoiceNUmber ;
   
      @FindBy(xpath = " //input[@name='amount']") 
      WebElement Amount ;
      
      @FindBy(xpath = "//input[@name='invoiceDate']") 
      WebElement date1 ;
      
      @FindBy(xpath = "//select[@name='paymentStatus']") 
      WebElement SelectDue ;
      
      @FindBy(xpath = "//button[text()='Submit Invoice']") 
      WebElement ClcikOnSubmit ;
      public void Submit()
      {      
    	  ClcikOnSubmit.click();
      }
    
      public void Due(String Du)
      {      
    	  Select s=new Select(SelectDue);
    	  s.selectByVisibleText(Du);
      }
      
      public void date11(String date)
      {      
    	  date1.sendKeys(date);
      }
      public void Amountt(String Amounttt)
      {      
    	  Amount.sendKeys(Amounttt);
      }
      public void NumberInvoice(String Invoive)
      {      
    	  InvoiceNUmber.sendKeys(Invoive);
      }
      public void SupplierID(String SupplierIDD)
      {      
    	  SupplierID.sendKeys(SupplierIDD);
      }
      public void PurchesIDD(String Perch)
      {      
    	  PerchaceID.sendKeys(Perch);
      }
      public void ClickInvoice()
      {      
    	  ClickInvoive.click();
      }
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
}

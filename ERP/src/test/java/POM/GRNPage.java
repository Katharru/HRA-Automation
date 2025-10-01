package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GRNPage {

	
	
	public WebDriver driver;
	 
    public  GRNPage(WebDriver driver)
    {
     this.driver=driver;
   	 PageFactory.initElements(driver, this);	
    }
      @FindBy(xpath = "//input[@formcontrolname='username']")
      WebElement Username;
      
      @FindBy(xpath = "//input[@formcontrolname=\"password\"]")
      WebElement Password;
      
      @FindBy(xpath = "//button[text()='Login']")
      WebElement lOgin;
      @FindBy(xpath = "//a[@href='/supplier']")
      WebElement ClickSupplierManager;
      
      @FindBy(xpath = "//a[text()='Purchase Orders']")
      WebElement ClickPurchesOrder;
      
      @FindBy(xpath = "//a[text()='GRN']")
      WebElement CickGRN;
      @FindBy(xpath = "//input[@name='purchaseOrderId']")
      WebElement EnterNumber;
      @FindBy(xpath = "//input[@type=\"date\"]")
      WebElement EnterDate;
      @FindBy(xpath = "//input[@type=\"text\"]")
      WebElement EnterRecievedBy;
      @FindBy(xpath = "//textarea[@placeholder=\"Optional\"]")
      WebElement Note;
      @FindBy(xpath = " //button[text()='Submit GRN']")
      WebElement SubmitGRN;
      
    //button[text()='Submit GRN']
    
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
      public void ClcikSupplierManager()
      {      
    	  ClickSupplierManager.click();
      }
      public void ClickPurches()
      {      
    	  ClickPurchesOrder.click();
      }
      public void ClickGRN()
      {      
    	  CickGRN .click();
      }
      public void EnterNumbers(String Number)
      {      
    	  EnterNumber.sendKeys(Number);
      }
      public void EnterDatee(String Date)
      {      
    	  EnterDate.sendKeys(Date);
      }
      public void EnterRecievedBy(String Recieved)
      {      
    	  EnterRecievedBy.sendKeys(Recieved);
      }
      public void EnterNote(String Notee)
      {      
    	  Note.sendKeys(Notee);
      }
      public void Submit()
      {      
    	  SubmitGRN.click();
      }
}

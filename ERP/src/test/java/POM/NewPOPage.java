package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class NewPOPage {
	public WebDriver driver;
	 
    public  NewPOPage(WebDriver driver)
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
      
      @FindBy(xpath = "//a[text()='New PO']")
      WebElement NewPOClick;
      @FindBy(xpath = "//select[@formcontrolname='supplierId']")
      WebElement selectName;
      
      
      @FindBy(xpath = "//input[@formcontrolname='orderDate']")
      WebElement orderDate;
      @FindBy(xpath = "//input[@formcontrolname='expectedDeliveryDate']")
      WebElement expireDate;
      @FindBy(xpath = "//select[@formcontrolname=\"status\"]")
      WebElement Status;
      @FindBy(xpath = "//button[text()='Add Item']")
      WebElement ADDitem;
      @FindBy(xpath = "//input[@formcontrolname=\"productId\"]")
      WebElement ProductID;
      @FindBy(xpath = "//input[@formcontrolname=\"quantity\"]")
      WebElement Quantity;
      @FindBy(xpath = "//input[@formcontrolname=\"pricePerUnit\"]")
      WebElement PricePerUnit;
      @FindBy(xpath = "//button[text()='Submit Order']")
      WebElement SubmitOrder;
      
      public void SelectDrop(String SlectName)
      {
    	  selectName.click();
      	 Select sort=new Select(selectName);
    	   sort.selectByVisibleText(SlectName);
      }
      public void OrderDate1(String Orderdatee)
      {
    	  orderDate.sendKeys(Orderdatee);
      }
      public void Expected(String Extecteddd)
      {
    	  expireDate.sendKeys(Extecteddd);
      }
      public void SelectStatus(String SelectStstus)
      {
    	  Status.click();
       	 Select sort=new Select(Status);
     	   sort.selectByVisibleText(SelectStstus); 
      }
      public void ClickAddItem()
      {
    	  ADDitem.click();
      }
      public void ProductIDD(String EnterProductID)
      {
    	  ProductID.sendKeys(EnterProductID);
      }
      public void Quantityy(String ProductQuantity)
      {
    	  Quantity.sendKeys(ProductQuantity);
      }
      public void PricePerUnittt(String ProductPerUnit)
      {
    	  PricePerUnit.sendKeys(ProductPerUnit);
      }
      public void Submit()
      {
    	  SubmitOrder.click();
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
      public void SupplierManager()
      {      
    	  ClickSupplierManager .click();
      }
      public void newPOClcik()
      {      
    	  NewPOClick .click();
      }
}

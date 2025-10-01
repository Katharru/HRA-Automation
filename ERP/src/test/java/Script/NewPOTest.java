package Script;

import org.openqa.selenium.Alert;
import org.testng.annotations.Test;

import Base.ProjectLevelSetup;
import POM.ChecKSupplierPage;
import POM.NewPOPage;

public class NewPOTest extends ProjectLevelSetup{
	@Test
	public void CheckNewPO() throws InterruptedException {
	driver.get("http://3.90.162.233/login");
	NewPOPage PO=new NewPOPage(driver);
	
	PO.Username("Shiv");
	Thread.sleep(2000);
	PO.Pass("Shiv@123");
	Thread.sleep(2000);
	PO.Button();
	Thread.sleep(5000);
	PO.SupplierManager();
	Thread.sleep(2000);
	PO.newPOClcik();
	Thread.sleep(2000);
	PO.SelectDrop(" Rushikesh Kathar ");
	Thread.sleep(2000);
	PO.OrderDate1("01012025");
	Thread.sleep(2000);
	PO.Expected("01012026");
	Thread.sleep(2000);
	PO.SelectStatus("Pending");
	Thread.sleep(2000);
	PO.ClickAddItem();
	Thread.sleep(2000);
	PO.ProductIDD("1");
	Thread.sleep(2000);
	PO.Quantityy("1");
	Thread.sleep(2000);
	PO.PricePerUnittt("200");
	Thread.sleep(2000);
	PO.Submit();
	Thread.sleep(2000);
	Alert alert=driver.switchTo().alert();
	alert.accept();
}}

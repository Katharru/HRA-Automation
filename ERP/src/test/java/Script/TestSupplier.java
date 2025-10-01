package Script;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.ProjectLevelSetup;
import POM.ChecKSupplierPage;
import POM.LoginPage;

public class TestSupplier extends ProjectLevelSetup{
	
@Test
public void CheckSupplier() throws InterruptedException

{
	driver.get("http://3.90.162.233/login");
	ChecKSupplierPage Supplier=new ChecKSupplierPage(driver);
	
	Supplier.Username("Shiv");
	Thread.sleep(2000);
	Supplier.Pass("Shiv@123");
	Thread.sleep(2000);
	Supplier.Button();
	Thread.sleep(5000);
	Supplier.SupplierManager();
	
	Supplier.Suppier();
	
String Actual=	driver.findElement(By.xpath("//td[text()='rushikathar3399@gmail.com']")).getText();
String Expected="rushikathar3399@gmail.com";
Assert.assertEquals(Actual, Expected);
}

	

}

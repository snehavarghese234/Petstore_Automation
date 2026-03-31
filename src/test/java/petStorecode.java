import Base.BrowserSetup;
import Pages.RegisterUser;
import Pages.SignInPage;
import Pages.ViewCart;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class petStorecode extends BrowserSetup {
    @Test(priority = 1)

public void registerusertest()
{
    SignInPage sn=new SignInPage(driver);
    sn.signin();
    sn.register();
    RegisterUser reg=new RegisterUser(driver);
    reg.setvalues("sneha12348","Test@123",
            "Test@123", "Sneha", "V",
            "sneha@test1.com","7881275215",
            "Address test 1",
            " Address", "Chengannur",
            "Kerala","567890","India" );
    reg.savedata();
}
@Test(priority = 2)
public void viewcarttest() throws IOException {
    ViewCart vc=new ViewCart(driver);
    vc.Viewcategory();
    vc.prod();
    vc.viewp();
    vc.order();
    vc.next();
    vc.checkitems();
    vc.confirm();

    //SCREENSHOT
    File ss=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
    FileHandler.copy(ss, new File("E:\\Screenshot/ss2.png"));
    String exp="Thank you, your order has been submitted.";
   WebElement m=driver.findElement(By.xpath("//li[text()='Thank you, your order has been submitted.']"));
    String act=m.getText();
    System.out.println("Text after placing order is:" +act);
    Assert.assertEquals(act, exp);
    driver.navigate().back();
    driver.close();
}

}

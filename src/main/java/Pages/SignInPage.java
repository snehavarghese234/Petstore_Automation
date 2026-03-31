package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignInPage {
    //<a href="/actions/Account.action?signonForm=">Sign In</a>
    public WebDriver driver;
    WebDriverWait wait;
    By signInbtn=By.xpath("//*[contains(text(),'Sign In')]");

    //<a href="/actions/Account.action?newAccountForm=">Register Now!</a>
    By registerlink=By.xpath("//*[contains(text(),'Register Now!')]");

    public SignInPage(WebDriver driver)
    {
        this.driver=driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }
    public void signin()
    {
        wait.until(ExpectedConditions.elementToBeClickable(signInbtn)).click();
        //driver.findElement(signInbtn).click();
    }
    public void register()
    {
        driver.findElement(registerlink).click();
    }
}

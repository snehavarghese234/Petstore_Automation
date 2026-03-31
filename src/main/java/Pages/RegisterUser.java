package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterUser {
    WebDriver driver;
    WebDriverWait wait;
    By userid = By.name("username");
    By password = By.name("password");
    By repeat = By.name("repeatedPassword");
    By fname = By.name("account.firstName");
    //input[@name="account.firstName"]
    By Lname = By.name("account.lastName");
    By email = By.name("account.email");
    By phnno = By.name("account.phone");
    By address = By.name("account.address1");
    By addresss2 = By.name("account.address2");
    By City = By.name("account.city");
    By state = By.name("account.state");
    By Zip = By.name("account.zip");
    By country = By.name("account.country");
    By savebtn=By.name("newAccount");

    public RegisterUser(WebDriver driver){

        this. driver=driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }
    public void setvalues(String uid, String pswd, String pwd, String ftname, String ltame,
                          String mail, String phn,String add,String add2, String Cty, String st, String code,
                          String ctry)
    {
        driver.findElement(userid).sendKeys(uid);
        driver.findElement(password).sendKeys(pswd);
        driver.findElement(repeat).sendKeys(pwd);
        driver.findElement(fname).sendKeys(ftname);
        driver.findElement(Lname).sendKeys(ltame);
        driver.findElement(email).sendKeys(mail);
        driver.findElement(phnno).sendKeys(phn);
        driver.findElement(address).sendKeys(add);
        driver.findElement(addresss2).sendKeys(add2);
        driver.findElement(City).sendKeys(Cty);
        driver.findElement(state).sendKeys(st);
        driver.findElement(Zip).sendKeys(code);
        driver.findElement(country).sendKeys(ctry);
    }
    public void savedata()
    {
        driver.findElement(savebtn).click();
    }
}



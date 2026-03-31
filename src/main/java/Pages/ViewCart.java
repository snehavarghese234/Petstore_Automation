package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ViewCart {
    WebDriver driver;
    WebDriverWait wait;

    By category = By.xpath("//*[@id=\"QuickLinks\"]/a[1]");
    By productid=By.xpath("//a[text()='FI-FW-01']");
    By viewproduct=By.xpath("//a[text()='EST-5']");
    By ord=By.xpath("//a[text()='Add to Cart']");
    By proceed=By.xpath("//a[text()='Proceed to Checkout']");
    By checkout=By.xpath("//input[@name='newOrder']");
    By cnfm=By.xpath("//a[text()='Confirm']");

public ViewCart(WebDriver driver)
{
    this.driver=driver;
    wait = new WebDriverWait(driver, Duration.ofSeconds(10));

}
public void Viewcategory() {
    wait.until(ExpectedConditions.elementToBeClickable(category)).click();
    //driver.findElement(category).click();
    }
    public void prod(){
    wait.until(ExpectedConditions.elementToBeClickable(productid)).click();
    }
    public void viewp()
    {
        wait.until(ExpectedConditions.elementToBeClickable(viewproduct)).click();
    }
    public void order()
    {
        wait.until(ExpectedConditions.elementToBeClickable(ord)).click();
    }
    public void next()
    {
        wait.until(ExpectedConditions.elementToBeClickable(proceed)).click();
    }
    public void checkitems()
    {
        wait.until(ExpectedConditions.elementToBeClickable(checkout)).click();
    }
public void confirm()
{
    wait.until(ExpectedConditions.elementToBeClickable(cnfm)).click();
}

}




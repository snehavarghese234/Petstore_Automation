package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class BrowserSetup {
public WebDriver driver;
@BeforeTest
public void setup()
{
    driver = new ChromeDriver();
    driver.manage().window().maximize();
}
@BeforeMethod
public void urlload() {

    driver.get("https://petstore.octoperf.com/actions/Catalog.action");
}

}

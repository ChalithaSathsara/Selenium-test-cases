import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.security.PublicKey;
import java.util.List;

public class ActionKeyBoardExample {


    WebDriver driver;

    @BeforeMethod
    public void openPage() throws InterruptedException {
        // Take me to dashboard
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        Thread.sleep(3000);


    }


    @Test
    public void keyBoardActionTest1() throws InterruptedException {
        driver.get("https://www.google.com/");
        WebElement googleSearchTextBox = driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
//        googleSearchTextBox.sendKeys("Welcome");
//
        Actions actions = new Actions(driver);
//        actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
//
//        Thread.sleep(5000);
//
//        actions.keyDown(Keys.SHIFT).sendKeys("apital letters").keyUp(Keys.SHIFT)
//                .keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL)
//                .keyDown(Keys.CONTROL).sendKeys("x").build().perform();


        //To write in capital in a text box

        actions.keyDown(googleSearchTextBox, Keys.SHIFT).sendKeys("Leran now").perform();


    }


    @Test
    public void keyBoardActionTest2() throws InterruptedException {
         driver.get("https://www.leafground.com/list.xhtml");
         Thread.sleep(4000);

        List<WebElement> Selected =  driver.findElements(By.xpath("//ul[@class='ui-widget-content ui-orderlist-list ui-corner-bottom ui-sortable']/li"));
        int size = Selected.size();
        System.out.println("Li count is"+Selected.size());

        Actions actions = new Actions(driver);
        actions.keyDown(Keys.CONTROL)
                .click(Selected.get(0))
                .click(Selected.get(1))
                .click(Selected.get(2))
                .perform();

    }

























}

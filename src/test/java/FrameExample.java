import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class FrameExample {



    WebDriver driver;

    @BeforeMethod
    public void openPage() throws InterruptedException {
        // Take me to dashboard
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/frame.xhtml");
        Thread.sleep(3000);
    }
    @Test
    public void farameTest(){

        //Click me inside frame

        driver.switchTo().frame(0);//use iframe index according to i frame order
        WebElement buton1 = driver.findElement(By.xpath("//button[@id='Click']"));
        buton1.click();

        String buttntext = buton1.getText();
        System.out.println("Button text" +buttntext);



        //Click me inside nested frame

        driver.switchTo().defaultContent();
        driver.switchTo().frame(2);
        driver.switchTo().frame("frame2");

        WebElement button3 = driver.findElement(By.id("Click"));
        button3.click();


        String buttntext3 = button3.getText();
        System.out.println("Button text" +buttntext3);




        //How many frame in this page

        driver.switchTo().defaultContent();
        List<WebElement> getIframeTagCount =  driver.findElements(By.tagName("iframe"));
        getIframeTagCount.size();
        System.out.println("Iframe count "+getIframeTagCount.size());

    }



}

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AlertExample {

    WebDriver driver;

    @BeforeMethod
    public void openPage(){
        // Take me to dashboard
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/alert.xhtml");


    }
    @Test
    public void alertTest() throws InterruptedException {

        //alert simple dialog

        WebElement alert = driver.findElement(By.id("j_idt88:j_idt91"));
        alert.click();
        Thread.sleep(3000);
        Alert alt = driver.switchTo().alert();
        alt.accept();


        //Alert (confirm log)
        WebElement confirmBox= driver.findElement(By.id("j_idt88:j_idt93"));
        confirmBox.click();
        Alert alt1 = driver.switchTo().alert();
        Thread.sleep(3000);
        alt1.dismiss();


        //Aleart prompt dialog

        WebElement propmtbox = driver.findElement(By.id("j_idt88:j_idt104"));
        propmtbox.click();
        Alert alt2 = driver.switchTo().alert();
        Thread.sleep(3000);
        String alertText = alt2.getText();
        System.out.println("Alert is" +alertText);
        alt2.sendKeys("my name is sathsara");
        alt2.accept();


    }



}

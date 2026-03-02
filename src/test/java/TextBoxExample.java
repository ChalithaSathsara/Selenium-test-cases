import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TextBoxExample {

    WebDriver driver;

    @BeforeMethod
    public void openPage() throws InterruptedException {
        // Take me to dashboard
       // ChromeOptions chromeoptions =new ChromeOptions();
       // chromeoptions.setBrowserVersion("145");
        driver = new ChromeDriver();
        driver.get("https://www.leafground.com/input.xhtml");
        Thread.sleep(3000);


    }
   @Test
    public void textBoxTests() {

        //type your name
        WebElement name = driver.findElement(By.id("j_idt88:name"));
        name.sendKeys("Chalitha Sathsara");


        //Append country to city
        WebElement appentCity = driver.findElement(By.id("j_idt88:j_idt91"));
        appentCity.sendKeys("India");

        //verify if text box is disable
        boolean enable = driver.findElement(By.name("j_idt88:j_idt93")).isEnabled();
        System.out.println("Is text box enable" + enable);

        //clear the text
        WebElement clear = driver.findElement(By.xpath("//*[@id=\"j_idt88:j_idt95\"]"));
        clear.clear();


        //Retrieve the typed text
        WebElement text = driver.findElement(By.id("j_idt88:j_idt97"));
        String value = text.getAttribute("value");
        System.out.println(value);


        //Type email and tab.confirm control moved to next element
        WebElement email = driver.findElement(By.id("j_idt88:j_idt99"));
        email.sendKeys("Chalithsathsara@gmail.com" + Keys.TAB + "Control move to next elements");

    }



}

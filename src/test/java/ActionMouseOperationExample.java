import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ActionMouseOperationExample {


    WebDriver driver;

    @BeforeMethod
    public void openPage() throws InterruptedException {
        // Take me to dashboard
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        Thread.sleep(3000);


    }

    @Test
    public void mouseOperationTest() throws InterruptedException {

        driver.get("https://www.leafground.com/drag.xhtml");

        System.out.println("1)<<<<Move to an elemenat operation>>>");

        Actions action = new Actions(driver);
        action.moveToElement(driver.findElement(By.id("menuform:j_idt37"))).perform();
        Thread.sleep(3000);
        action.moveToElement(driver.findElement(By.id("menuform:j_idt38"))).perform();
        Thread.sleep(3000);
        action.moveToElement(driver.findElement(By.id("menuform:j_idt39"))).perform();


//        Actions action = new Actions(driver);
//        action.moveToElement(driver.findElement(By.id("menuform:j_idt37")))
//                .moveToElement(driver.findElement(By.id("menuform:j_idt38")))
//                .moveToElement(driver.findElement(By.id("menuform:j_idt39"))).perform();

  //easy method


        System.out.println("2)<<<<Drag and drop operation>>>");

        WebElement from = driver.findElement(By.id("form:drag"));
        WebElement to = driver.findElement(By.id("form:drop"));

        //action.clickAndHold(from).moveToElement(to).release(to).perform(); //1st way
        action.dragAndDrop(from, to).perform();





        System.out.println("1)<<<<Slider operation>>>");

        WebElement sliderpoint1 = driver.findElement(By.xpath("//div[@id='form:j_idt125']//span[1]"));
        System.out.println("slider point 1 before moving"+sliderpoint1.getLocation());
        action.dragAndDropBy(sliderpoint1, 50,0).perform();
        System.out.println("slider point 1 After moving"+sliderpoint1.getLocation());
    }



    @Test
    public void mouseOperationTest2() throws InterruptedException {

        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");

        WebElement rightClickButton = driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
        Actions actions1 = new Actions(driver);
        actions1.contextClick(rightClickButton).perform();

        driver.findElement(By.xpath("//span[normalize-space()='Edit']")).click();
        Alert alert = driver.switchTo().alert();
        Thread.sleep(2000);
        System.out.println("Alert show the text as : "+alert.getText());
        alert.accept();

    }











}

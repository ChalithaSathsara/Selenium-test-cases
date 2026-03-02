import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class WindowsExample {


    WebDriver driver;

    @BeforeMethod
    public void openPage() throws InterruptedException {
        // Take me to dashboard
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.leafground.com/window.xhtml;jsessionid=node013r4kp07ktokc1k480y6bz84c813261173.node0");
        Thread.sleep(3000);


    }
    @Test
    public void windowsTest() throws InterruptedException {

        //click and confirm new window is open

        String oldWindow  = driver.getWindowHandle();
        System.out.println("Perent Window" +oldWindow);

       WebElement openButton = driver.findElement(By.xpath("//button[@id='j_idt88:new']"));
        openButton.click();
       Thread.sleep(3000);

        Set<String> handles = driver.getWindowHandles();
        System.out.println("handle size" +handles);

//        for(String newWindow:handles){
//            System.out.println(newWindow);
//            driver.switchTo().window(newWindow);
//            System.out.println("Page title is" +driver.getTitle());
//
//
//        }
//
//        driver.close();
//
//        driver.switchTo().window(oldWindow);

//        WebElement openButton1 = driver.findElement(By.xpath("//span[normalize-space()='Open']"));
//        boolean openButtonVisibility = openButton1.isDisplayed();
//        System.out.println("Open button visibility" +openButtonVisibility);


        //Second method - using list
        List<String> list = new ArrayList<>(handles); //Conversting set to the list
        if(list.size() > 1){
            driver.switchTo().window(list.get(1));
            System.out.println("Child tab title is" +driver.getTitle());
            driver.close();
            driver.switchTo().window(oldWindow);

        }



        WebElement openButton1 = driver.findElement(By.xpath("//span[normalize-space()='Open']"));
        boolean oprnButtonVisibility = openButton1.isDisplayed();
        System.out.println("Open button visibility" +oprnButtonVisibility);



        //Find the number of open tabs

        WebElement multiWindowButton = driver.findElement(By.xpath("//button[@id='j_idt88:j_idt91']"));
        multiWindowButton.click();
        Thread.sleep(3000);

        Set<String> multiWindowsCount = driver.getWindowHandles();
        int windowsCount = multiWindowsCount.size();
        System.out.println("Number of windows open "+windowsCount);



        //Close all windows except primary window

        WebElement dontclosemeButton = driver.findElement(By.xpath("//button[@id='j_idt88:j_idt93']"));
        dontclosemeButton.click();
        Thread.sleep(3000);

        Set<String> newmultiWindowsCount = driver.getWindowHandles();

        for (String AllWindows:newmultiWindowsCount){

            if(!AllWindows.equals(oldWindow)){
                driver.switchTo().window(AllWindows);
                driver.close();
            }

        }

        driver.quit();





    }



}

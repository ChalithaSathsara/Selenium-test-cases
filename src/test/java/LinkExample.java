import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class LinkExample {

    WebDriver driver;
    @BeforeMethod
    public void openPage(){
        // Take me to dashboard
        driver = new ChromeDriver();
        driver.get("https://www.leafground.com/link.xhtml;jsessionid=node0132aecgwg4ic21x0lpw05ool7312986964.node0");


    }
    @Test
    public void LinkTest(){
        // Take me to dashboard
        WebElement homelink = driver.findElement(By.linkText("Go to Dashboard"));
        homelink.click();
        driver.navigate().back();

        //find destination
        WebElement whereToGo = driver.findElement(By.partialLinkText("Find the URL"));
        String path =whereToGo.getAttribute("href");
        System.out.println("This link is going to" +path);

        //Broken link
        WebElement BrokebLink = driver.findElement(By.linkText("Broken?"));
        BrokebLink.click();

        String title = driver.getTitle();
        if(title.contains("404")){
            System.out.println("Link is broken");
        }
        else {
            System.out.println("link is not broken");
        }
        driver.navigate().back();


        //duplicate link
        WebElement homelink1 = driver.findElement(By.linkText("Go to Dashboard"));
        homelink1.click();
        driver.navigate().back();


        //count page links
        List<WebElement>  countfullpagelinks= driver.findElements(By.tagName("a"));
        int pagelinkout = countfullpagelinks.size();
        System.out.println("Count of full page link"+pagelinkout);


        //count layouts link
        WebElement layoutelements = driver.findElement(By.className("layout-main-content"));
        layoutelements.findElements(By.tagName("a"));
        List<WebElement>  countoflayoutslinks= layoutelements.findElements(By.tagName("a"));
        System.out.println("Count of full layouts link"+countoflayoutslinks.size());
    }
}

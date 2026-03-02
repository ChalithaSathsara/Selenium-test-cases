import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ButtonExample {

    WebDriver driver;

    @BeforeMethod
    public void openPage(){
        // Take me to dashboard
        driver = new ChromeDriver();
        Dimension newsize = new Dimension(800,600);
        driver.manage().window().setSize(newsize);
        driver.get("https://www.leafground.com/button.xhtml;jsessionid=node06h6rg3wch66ufrg19jje2q9913021485.node0");





    }

    @Test
    public void buttonTest(){

        //Click and confirm title
        driver.findElement(By.xpath("//button[@id='j_idt88:j_idt90']")).click();
        String expectedTitle = "Dashboard";
        String actualTitle = driver.getTitle();

        if(expectedTitle.equals(actualTitle)){

            System.out.println("Actual title same as expected");
        }
        else
        {
            System.out.println("Actual title not same as expected");

        }

        //Find the position of the submit button

        driver.navigate().back();
        WebElement submit = driver.findElement(By.id("j_idt88:j_idt94"));
        Point xypoint= submit.getLocation();
        int x = xypoint.getX();
        int y = xypoint.getY();
        System.out.println("x position is" + x + "y position is" +y);

        //Find the save button color

        WebElement btnColor = driver.findElement(By.id("j_idt88:j_idt96"));
        String color = btnColor.getCssValue("background-color");
        System.out.println("Button color is"+color);


        //find the hight and width of button

        WebElement size = driver.findElement(By.id("j_idt88:j_idt98"));
        int hight = size.getSize().getHeight();
        int width = size.getSize().getWidth();
        System.out.println("Hight is"+hight);
        System.out.println("Width is"+width);



    }



}

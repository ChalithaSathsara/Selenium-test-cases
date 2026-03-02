import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class RadioCheackBoxExample {


    WebDriver driver;

    @BeforeMethod
    public void openPage(){
        // Take me to dashboard
        driver = new ChromeDriver();
        Dimension newsize = new Dimension(800,600);
        driver.manage().window().setSize(newsize);


    }
    @Test
    public void radioTest(){

        //find the default select radio button
        driver.get("https://www.leafground.com/radio.xhtml");
        WebElement chorm = driver.findElement(By.id("j_idt87:console1:0"));
        boolean chormRadioOption = chorm.isSelected();
        boolean firefoxRadioOption = driver.findElement(By.id("j_idt87:console1:1")).isSelected();
        boolean safariRadioOption = driver.findElement(By.id("j_idt87:console1:2")).isSelected();
        boolean edgeRadioOption = driver.findElement(By.id("j_idt87:console1:3")).isSelected();

        if(chormRadioOption){
            String chromtext = driver.findElement(By.xpath("//label[@for='j_idt87:console1:0']")).getText();
            System.out.println("defult selcted radio button" +chromtext);


        } else if (firefoxRadioOption) {
            String fireFoxtext = driver.findElement(By.xpath("//label[@for='j_idt87:console1:1']")).getText();
            System.out.println("defult selcted radio button" +fireFoxtext);

        }else if (safariRadioOption) {
            String safariFoxtext = driver.findElement(By.xpath("//label[@for='j_idt87:console1:2']")).getText();
            System.out.println("defult selcted radio button" +safariFoxtext);

        }else if (edgeRadioOption) {
            String edgeFoxtext = driver.findElement(By.xpath("//label[@for='j_idt87:console1:3']")).getText();
            System.out.println("defult selcted radio button" +edgeFoxtext);

        }


        //select the age group (only if not selected)

        WebElement myAgeGrup = driver.findElement(By.id("j_idt87:age:0"));
        boolean isCheacked = myAgeGrup.isSelected();

        if(!isCheacked){

            driver.findElement(By.xpath("//label[@for='j_idt87:age:0']")).click();
        }



    }

    @Test
    public void cheackBoxTest(){

        //selected wanted checkbox  and verifying those checkbox selected status

        driver.get("https://www.leafground.com/checkbox.xhtml");
        List<WebElement> Checkboxelements =  driver.findElements(By.xpath("(//table[@id='j_idt87:basic'])//label"));
        for (WebElement element:Checkboxelements){
            if(!(element.getText().equals("Others"))){
                element.click();
            }

        }

        for (int i =1; i<Checkboxelements.size();i++){
            boolean cheackBooxstatus =
                    driver.findElement(By.xpath("((//table[@id='j_idt87:basic'])//input)[" + i + "]"))
                            .isSelected();
            System.out.println("Cheack box" + i + "Selected status is:" +cheackBooxstatus);

        }



    }



}

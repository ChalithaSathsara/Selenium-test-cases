import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class DropDownExample {


    WebDriver driver;

    @BeforeMethod
    public void openPage(){
        // Take me to dashboard
        driver = new ChromeDriver();
        Dimension newsize = new Dimension(800,600);
        driver.manage().window().setSize(newsize);


    }
    @Test
    public void DropdownTest() throws InterruptedException {

        //select values from drop down
        driver.get("https://www.leafground.com/select.xhtml;jsessionid=node01ez2vrkeoc4tf3b7sotxocra513033709.node0");
        WebElement dropdown = driver.findElement(By.xpath("//select[@class='ui-selectonemenu']"));
        Select select = new Select(dropdown);
        select.selectByIndex(1);
        Thread.sleep(3000);
        select.selectByVisibleText("Playwright");
        Thread.sleep(3000);


        //Get the number of drop down options

        List<WebElement> AllOptions =  select.getOptions();
        int size = AllOptions.size();
        System.out.println("Number of elements dropdown" +size);
        for(WebElement element:AllOptions)
        {
            System.out.println(element.getText());

        }


        //use sendkey select the dropdown

        dropdown.sendKeys("Cypress");
        Thread.sleep(3000);

        //selecting values in boostrap dropdown

        WebElement dropdown2 = driver.findElement(By.xpath("//div[@id='j_idt87:country']"));
        dropdown2.click();
        List<WebElement> listofdropdown = driver.findElements(By.xpath("//ul[@id='j_idt87:country_items']/li"));
        for(WebElement element:listofdropdown)
        {
            String dropdownvalue = element.getText();
            if(dropdownvalue.equals("USA")){
               element.click();
               break;

            }

        }



    }
    //Google search - pick value from suggestion
    @Test
    public void googleSearchDropDown() throws InterruptedException {
        driver.get("https://www.google.com/");
        WebElement search = driver.findElement(By.name("q"));
        search.sendKeys("palitha");
        Thread.sleep(3000);
        List<WebElement> googlesearchList = driver.findElements(By.xpath("//ul[@role = 'listbox']/li//div[@class ='wM6W7d']"));
        googlesearchList.size();
        for (WebElement element:googlesearchList){
            String name=element.getText();
            System.out.println(element.getText());

            if(name.equals("palitha thewarapperuma")){
                element.click();
                break;
        }


            //Handle Hidden Auto Suggestions Drop Down And Search using DOM Debugger Trick



        }



    }
}

package dev.victoire.learning

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChomeDriver;

public class ElementLookupPractice{
    public static void main(String[] arg){
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.selenium.dev/selenium/web/web-form.html");

            // Locate the text box using its name
            WebElement textBox = driver.findElement(By.name("my-text"));

            System.out.println("Located element tag:"+ textBox.getTagName());

            // Locate the submit button using its tag name
            WebElement submit button using its tag name
            WebElement submitButton = driver.findElement(By.tagName("button"));
            
            System.out.println("Located button tag: "+ submitButton.getTagName());
             
        }finally{
            driver.quit();
        }
    }


}

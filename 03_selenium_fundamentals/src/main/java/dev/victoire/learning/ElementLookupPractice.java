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
            WebElement textBox = driver.findElement(By.name("my-text"));

            System.out.println("Located element tag:"+ textBox.getTagName());
        }finally{
            driver.quit();
        }
    }


}

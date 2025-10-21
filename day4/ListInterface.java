package week3.day4;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ListInterface {

	public static void main(String[] args) {
		
			ChromeOptions note = new ChromeOptions();
			note.addArguments("guest");
			
			
			ChromeDriver driver = new ChromeDriver(note);
			driver.manage().window().maximize();
			driver.get("https://www.amazon.in");
			driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Phones",Keys.ENTER);
			List<WebElement> price = driver.findElements(By.xpath("//span[@class='a-price-whole']"));
			
			for (int i = 0; i<price.size();i++) {
				String MobilePrices = price.get(i).getText();
				System.out.println(MobilePrices);
			}

	}

}

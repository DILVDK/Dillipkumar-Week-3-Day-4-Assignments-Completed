package week3.day4;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MyntraHome {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		//Step 1 :  Launch the URL https://www.myntra.com/
		driver.get("https://www.myntra.com/");
		
		// Step 2 : In the search box, type as "bags" and press enter
		driver.findElement(By.xpath("//input[@class='desktop-searchBar']")).sendKeys("bags",Keys.ENTER);
		//To the left of the screen under "Gender" click on "Men"
		Thread.sleep(3000);
		
		//Step 3 : To the left of the screen under "Gender" click on "Men"
		WebElement gender = driver.findElement(By.xpath("(//input[@value='men,men women'])/following-sibling::div"));
		
		driver.executeScript("arguments[0].click();", gender);
		System.out.println("Radio button clicked successfully");
		
		
		Thread.sleep(3000);
		//Step 4 : Under "Category" click "Laptop bags"
		WebElement cate =driver.findElement(By.xpath("//input[@value='Laptop Bag']"));
		driver.executeScript("arguments[0].click();", cate);
		System.out.println("Category ' Laptop Bags' clicked succcessfully ");
		
		//Step 5 : Print the count of the items found
		Thread.sleep(3000);
		String count = driver.findElement(By.xpath("//span[@class='title-count']")).getText();
		//driver.executeScript("arguments[0]., args)
		System.out.println("The Count of the Items found are : " + count );
		
		//Step 6 : - Get the list of brand of the products displayed in the page and print the list.
		Thread.sleep(3000);
		List<WebElement> elements = driver.findElements(By.xpath("//h3[@class='product-brand']"));
		for(WebElement list : elements ) {
			System.out.println(" The list of Brand of the Products  are "   + list.getText());
		}
		
		//Step 7 : Get the list of names of the bags and print it
		
		Thread.sleep(3000);
		List<WebElement> bagnames = driver.findElements(By.xpath("//h4[@class='product-product']"));
		for(WebElement baglist : bagnames ) {
			
			System.out.println(" The list of Names of the Bags are "   + baglist.getText());
		}
		
		
	}

}
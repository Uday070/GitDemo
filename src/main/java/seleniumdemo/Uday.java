package seleniumdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class Uday {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver",
            "C:\\Users\\user\\eclipse-workspace\\seleniumdemo\\Resources\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        TestCase1(driver);
        TestCase2(driver);
        TestCase3(driver);
        TestCase4(driver);
        TestCase5(driver);
        driver.quit();
    }
    static void TestCase1(WebDriver driver) {
    	driver.get("https://www.namecheap.com");
    	String currentTitle = driver.getTitle();
    	if (currentTitle.equals("Buy a domain name - Register cheap domain names from $0.99 - Namecheap")) {
    	System.out.println("✅ Test Passed!");
    	}
    }
    
    static void TestCase2(WebDriver driver) {
    	driver.get("https://www.namecheap.com");
    	String getFullPageSource = driver.getPageSource();
    	System.out.println(getFullPageSource);
    }
    
    static void TestCase3(WebDriver driver) {
    	driver.get("https://www.namecheap.com");
    	String getFullPageSource = driver.getPageSource();
    	if(driver.getPageSource().contains("Register a domain name to start")) {
    		System.out.println("Yes");
    	}
    	else {
    		System.out.println("No");
    	}
    }
    
    static void TestCase4(WebDriver driver) {
    	driver.get("https://www.namecheap.com");
    	driver.manage().window().maximize();
    	driver.findElement(By.className("gb-text-truncate gb-d-block")).sendKeys("sdet.to");
    }
    static void TestCase5(WebDriver driver) {
    	
    }
}









































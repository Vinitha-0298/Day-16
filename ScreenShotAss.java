package demo;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScreenShotAss {

	public static void main(String[] args) throws IOException {
		String path= "C:\\Users\\Admin\\eclipse-workspace\\demo\\screenshot\\screen1.png";
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Actions mouseAction=new Actions(driver);
		mouseAction.scrollByAmount(0,500).perform(); 
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File destni=new File(path);
		FileUtils.copyFile(source, destni);
		driver.close();	
     }

}

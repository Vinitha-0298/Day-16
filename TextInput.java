package demo;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextInput {

	public static void main(String[] args) throws IOException {
		String path= "C:\\Users\\Admin\\eclipse-workspace\\demo\\screenshot\\textscreenshot.png";
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.qa-practice.com/");
		WebElement button=driver.findElement(By.xpath("//a[@href=\"/elements/input/simple\"]"));
        File src=button.getScreenshotAs(OutputType.FILE);
        File destni=new File(path);
        FileUtils.copyFile(src, destni);
	}

}

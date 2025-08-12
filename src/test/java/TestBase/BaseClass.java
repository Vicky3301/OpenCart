package TestBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.text.RandomStringGenerator;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


public class BaseClass {
	
	public WebDriver driver;
    protected final Logger logger = LoggerFactory.getLogger(getClass());
    public Properties p;
	
	
    
	@BeforeClass(groups= {"sanity","regression","master","dataDriven"})
	
	public void setup() throws IOException {
		
		FileInputStream fis= new FileInputStream("src/test/resources/config.properties");
		p=new Properties();
		p.load(fis);
		
		
		driver=new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appUrl"));
		driver.manage().window().maximize();
	}
	
	
	@AfterClass(groups= {"sanity","regression","master","dataDriven"})        
	public void tearDown() {
		driver.quit();
	}
	
	
	
	public String captureScreen(String tname) throws IOException {
		if (driver == null) {
            throw new IllegalArgumentException("Driver is null in captureScreen");
        }
		String timeStamp=new SimpleDateFormat("yyyy.MM.DD.HH.mm.ss").format(new Date());
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		File sourceFile=ts.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath =System.getProperty("user.dir")+"/screenshots/"+tname+"_"+timeStamp;
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
		return targetFilePath;
	}
	
	public String randomAlphaNumeric() {
        RandomStringGenerator generator = new RandomStringGenerator.Builder()
            .withinRange('0', 'z') // broad range covering digits and letters
            .filteredBy(Character::isLetterOrDigit) // filter only letters and digits
            .build();
        return generator.generate(10); // generate 10-character alphanumeric string
    }
	
	public String randomString() {
	    RandomStringGenerator generator = new RandomStringGenerator.Builder()
	        .withinRange('a', 'z') // only lowercase; use 'A' to 'Z' if needed
	        .build();
	    return generator.generate(5);
	}
	
	public String randomNumeric() {
        RandomStringGenerator generator = new RandomStringGenerator.Builder()
            .withinRange('0', '9') // digits only
            .build();
        return generator.generate(10); // 10-digit number
    }
	
}

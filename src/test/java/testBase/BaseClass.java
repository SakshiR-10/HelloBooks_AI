package testBase;
import java.io.File;
import java.io.FileReader;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.hpsf.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass {
    public WebDriver driver;
    public Logger logger;
    public Properties p;

    @BeforeClass(groups= {"sanity","regression","master"})
    @Parameters({"os" ,"browser"})
    public void setUp(@Optional("Windows")String os,String br) throws Exception
    {
        FileReader file =new FileReader("./src//test/resources/config.properties");
        p=new Properties();
        p.load(file);

        logger=LogManager.getLogger(BaseClass.class);

        switch(br.toLowerCase())
        {
            case "chrome" : driver = new ChromeDriver(); break;
            case "edge"   : driver = new EdgeDriver(); break;
            case "firefox": driver = new FirefoxDriver(); break;
            default : System.out.println("Invalid Browser Name"); return;
        }
        logger.info("launch browser");

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(p.getProperty("webURL"));

        System.out.println("started");
    }

    @AfterClass(groups= {"sanity","regression","master"})
    public void tearDown(){
        driver.quit();
    }

    public String randomString()
    {
        String generateString = RandomStringUtils.randomAlphabetic(6);
        return generateString;
    }

    public String randomNum()
    {
        String generateNum = RandomStringUtils.randomNumeric(10);
        return generateNum;
    }


    public String randomAlphanumeric()
    {
        String generatestr = RandomStringUtils.randomAlphabetic(3);
        String generatenum =RandomStringUtils.randomNumeric(3);
        String alphanum =generatestr+"@"+generatenum;
        return alphanum;

    }

    public String captureScreen(String tname)
    {
        String timeStamp = new SimpleDateFormat("yyyy.mm.dd.hh.mm.ss").format(new Date());
        TakesScreenshot ts = (TakesScreenshot)driver;
        File sourceFile =ts.getScreenshotAs(OutputType.FILE);
        String targetFilePath = System.getProperty("user.dir")+"\\Screenshots\\"+tname+" "+timeStamp+".png";
        File targetFile = new File(targetFilePath);
        sourceFile.renameTo(targetFile);
        return targetFilePath;
    }

}

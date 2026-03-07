package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class loginToNdosiWebsite {
    WebDriver driver;

    @Test
    public void loginWithValidDetails() throws InterruptedException {

        driver = new ChromeDriver();
        driver.get("https://ndosisimplifiedautomation.vercel.app/#overview");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")).click();
        driver.findElement(By.id("login-email")).sendKeys("livhuirenemunyai@gmail.com");
        driver.findElement(By.id("login-password")).sendKeys("Livhu901223129@");
        driver.findElement(By.id("login-submit")).click();

        Thread.sleep(5000);// Wait for 5 seconds to observe the result (not recommended for real tests, use explicit waits instead)

        driver.findElement(By.xpath("//*[@id=\"app-main-content\"]/section/div[1]/h2")).isDisplayed();
        String myCoursesText = driver.findElement(By.xpath("//*[@id=\"app-main-content\"]/section/div[1]/h2")).getText();
        System.out.println(myCoursesText);
        Assert.assertEquals(myCoursesText,"Welcome back, Boika! \uD83D\uDC4B");
    }

}

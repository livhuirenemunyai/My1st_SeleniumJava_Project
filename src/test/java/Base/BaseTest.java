package Base;

import Utilities.BrowserFactory;

public class BaseTest {
    BrowserFactory browserFactory = new BrowserFactory();//declaring the browser factory class to be used in the test class

     public final String url = "https://ndosisimplifiedautomation.vercel.app/";
     public final String browserChoice = "chrome";

     public final WebDriver driver = browserFactory.startBrowser(browserChoice, url);
     public LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
}

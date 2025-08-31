import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Browser {

    String browserName;

    public Browser(String browserName){
        this.browserName = browserName;
    }

    public WebDriver getDriver(){
        if(browserName.equals("chrome")){
            return new ChromeDriver();
        }
        else if(browserName.equals("firefox")){
            return new FirefoxDriver();
        }
        else{
            return new EdgeDriver();
        }
    }


}


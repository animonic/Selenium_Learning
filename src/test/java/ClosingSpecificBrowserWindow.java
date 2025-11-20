import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.Set;

public class ClosingSpecificBrowserWindow {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        driver.findElement(By.linkText("OrangeHRM, Inc")).click();
        Set<String> windowIDs = driver.getWindowHandles();
        for (String winId : windowIDs) {
            String title = driver.switchTo().window(winId).getTitle(); // можно использовать URL driver.switchTo().window(winId).getCurrentUrl();
            //тогда сравнивают с url и закрывают страницу по url
            System.out.println(title);
            if (title.equals("Human Resources Management Software | HRMS | OrangeHRM") || title.equals("some other title")) {
                driver.close();

            }


        }
    }
}

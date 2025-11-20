import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserMethods {
    public static void main(String[] args) throws InterruptedException {
        // Мы используем 'throws InterruptedException' из-за вызовов Thread.sleep().

        WebDriver driver = new ChromeDriver(); // Создаем экземпляр драйвера Chrome и начинаем сессию.
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(5000);
        driver.findElement(By.linkText("OrangeHRM, Inc")).click();
        Thread.sleep(5000);

        /**
         * ----------------------------------------------------------------------
         * МЕТОД 1: driver.close()
         * ----------------------------------------------------------------------
         * НАЗНАЧЕНИЕ: Закрывает ТОЛЬКО ТЕКУЩЕЕ АКТИВНОЕ ОКНО/ВКЛАДКУ.
         * ПОВЕДЕНИЕ: Сессия WebDriver (соединение с процессом браузера) остается активной.
         * РИСКИ: Если вызвать, находясь в единственном окне, сессия останется активной,
         * но WebDriver не сможет выполнить никаких дальнейших команд (может выбросить NoSuchSessionException).
         */

        // driver.close();

        /**
         * ----------------------------------------------------------------------
         * МЕТОД 2: driver.quit()
         * ----------------------------------------------------------------------
         * НАЗНАЧЕНИЕ: Безопасно завершает сессию WebDriver.
         * ПОВЕДЕНИЕ: Закрывает ВСЕ открытые окна/вкладки, связанные с этим экземпляром драйвера,
         * и убивает процесс драйвера (chromedriver.exe, geckodriver и т.д.) в операционной системе.
         * ЛУЧШАЯ ПРАКТИКА: Всегда используйте этот метод в конце теста, чтобы избежать утечек памяти
         * и остающихся активных процессов.
         */
        driver.quit();
    }
}

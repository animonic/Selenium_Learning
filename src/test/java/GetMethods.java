import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.Set;

/**
 * ======================================================================
 * МЕТОДЫ ПОЛУЧЕНИЯ ИНФОРМАЦИИ (GET METHODS) - МИНИ-ЛЕКЦИЯ
 * ======================================================================
 * Эти методы WebDriver используются для ИЗВЛЕЧЕНИЯ ИНФОРМАЦИИ ИЗ БРАУЗЕРА,
 * а не для взаимодействия с элементами (click, sendKeys). Они критически важны
 * для ВЕРИФИКАЦИИ (проверок).
 *
 * 📘 ОСНОВНЫЕ МЕТОДЫ:
 *
 * 1. driver.get(url):
 * - Назначение: Навигация. Использует URL для запуска веб-приложения.
 * - Возвращаемый тип: Ничего не возвращает (Void). Выполняет действие.
 *
 * 2. driver.getTitle():
 * - Назначение: Возвращает заголовок веб-страницы (текст на вкладке браузера).
 * - Возвращаемый тип: String. Полезно для ВЕРИФИКАЦИИ, что мы на нужной странице.
 *
 * 3. driver.getCurrentUrl():
 * - Назначение: Возвращает адрес (URL) веб-страницы.
 * - Возвращаемый тип: String. Полезно для ВЕРИФИКАЦИИ после редиректов.
 *
 * 4. driver.getPageSource():
 * - Назначение: Возвращает исходный код страницы (HTML, JS, CSS).
 * - Возвращаемый тип: String. Чаще всего используется для ОТЛАДКИ.
 *
 * 5. driver.getWindowHandle():
 * - Назначение: Возвращает идентификатор (Handle) ОДНОГО активного окна/вкладки.
 * - Возвращаемый тип: String. Нужен, чтобы возвращаться к этому окну после переключения.
 *
 * 6. driver.getWindowHandles():
 * - Назначение: Возвращает идентификаторы ВСЕХ открытых окон/вкладок.
 * - Возвращаемый тип: Set<String> (набор). Порядок ID не гарантирован.
 * ======================================================================
 */
public class GetMethods {
    public static void main(String[] args) throws InterruptedException {
        // 'throws InterruptedException' требуется из-за использования Thread.sleep().

        WebDriver driver = new ChromeDriver();

        // 1. driver.get(url) 🌐
        // Открываем URL в браузере.
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Используем Thread.sleep() только для демонстрации.
        Thread.sleep(5000);

        // 2. driver.getTitle() 📑
        // Получаем и выводим заголовок страницы для верификации.
        String pageTitle = driver.getTitle();
        System.out.println("Page Title: " + pageTitle);

        // 3. driver.getCurrentUrl() 🔗
        // Получаем и выводим текущий URL для верификации.
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);

        // 4. driver.getPageSource() 📄
        // Получаем полный исходный код страницы.
         System.out.println(driver.getPageSource());

        // 5. driver.getWindowHandle() 🆔
        // Получаем уникальный ID текущего активного окна.
        String windowID = driver.getWindowHandle();
        System.out.println("Current Window ID: " + windowID);

        // 6. driver.getWindowHandles() 🧩
        // Получаем набор ID всех открытых окон.
        driver.findElement(By.linkText("OrangeHRM, Inc")).click();
        Set<String> windowIDs = driver.getWindowHandles();
        System.out.println("All Window IDs: " + windowIDs);

        // 7. driver.quit() 🛑
        // Безопасно завершаем сессию WebDriver, закрывая все окна.
        driver.quit();
    }
}
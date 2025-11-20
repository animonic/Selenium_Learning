import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.MalformedURLException;
import java.net.URL;

/**
 * 1. driver.navigate().to()
 * ➡️ Реализация driver.navigate().to(URL) и его Отличия от driver.get(URL)
 * Метод driver.navigate().to(URL) является частью интерфейса Navigation (который возвращается методом driver.navigate()) и используется для загрузки новой веб-страницы в браузере.
 * ⚙️ Как Реализован driver.navigate().to()
 * Лекция справедливо отмечает, что на функциональном уровне driver.navigate().to() реализован как обёртка (wrapper) над методом driver.get().
 * Вызов Навигации: Сначала вызывается метод driver.navigate(), который возвращает объект, реализующий интерфейс Navigation.
 * Обработка URL: Метод to() принимает URL в двух форматах:
 * Строка (String): Если передан URL в виде строки, он напрямую передается внутреннему методу get().
 * Объект URL (java.net.URL): Если передан объект URL (как вы указали в примере driver.navigate().to(myURL)), метод to() сначала преобразует этот объект обратно в строку, а затем передает эту строку внутреннему методу get().
 * Внутренний Вызов get(): В конечном счете, именно реализация driver.get() выполняет фактическую команду отправки запроса браузеру для загрузки страницы.
 * Вывод: Функционально оба метода выполняют одну и ту же задачу, поскольку to() внутренне вызывает get().
 */
public class NavigationalDemo {
    public static void main(String[] args) throws MalformedURLException {
        WebDriver driver = new ChromeDriver();
        // driver.get("https://demo.nopcommerce.com/"); // accepts URL only in the string format
        // Работает точно так же как и команда driver.get()
        // driver.navigate().to("https://demo.nopcommerce.com/");
        URL myURL = new URL("https://demo.nopcommerce.com/"); //это альтернатива в автоматизации такое не используется, в основном передеется url в виде строки
        driver.navigate().to(myURL); // accepts URL in the string format & object format
        // принимает url адрес в виде объекта url адреса или в строковом формате
        //driver.navigate().to("https://demo.nopcommerce.com/");
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.navigate().back();
        System.out.println("Current URL: " + driver.getCurrentUrl());
        driver.navigate().forward();
        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Current Window ID: " + driver.getWindowHandle());
        driver.navigate().refresh();
        driver.quit();




    }
}

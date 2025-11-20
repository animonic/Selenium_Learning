import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class HandleBrowserWindows {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        // Устанавливаем неявное ожидание. Драйвер будет ждать появления элементов до 10 секунд.
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

        // Кликаем по ссылке, которая открывает новую вкладку (target="_blank")
        // Визуально вкладка открылась, НО драйвер все еще "сидит" на старой странице.
        driver.findElement(By.linkText("OrangeHRM, Inc")).click();

        // Что такое WindowHandle?
        // Это уникальный ID вкладки (набор букв и цифр).
        // getWindowHandles() возвращает Set (набор) всех открытых ID.
        // Используем Set, потому что ID уникальны и не повторяются.
        Set<String> windowIDs = driver.getWindowHandles();

        // ================================================================
        // ПОДХОД №1: Используем List (Удобно, когда мы знаем точное кол-во окон: 2 или 3)
        // ================================================================

        // Проблема Set в том, что у него нет индексов (нельзя сказать "дай мне 0-й элемент").
        // Поэтому мы превращаем Set в ArrayList. Теперь у нас есть индексы [0], [1] и т.д.
        List<String> windowList = new ArrayList<>(windowIDs);

        // Обычно 0-й элемент — это родительское окно (то, которое было открыто первым)
        String ParentID = windowList.get(0);
        // 1-й элемент — это дочернее окно (которое открылось после клика)
        String ChildID = windowList.get(1);

        // Проверка: выводим заголовок ДО переключения.
        // Он покажет заголовок первой страницы (Login), хотя визуально мы видим новую.
        System.out.println("Заголовок до переключения: " + driver.getTitle());

        // --- ПЕРЕКЛЮЧЕНИЕ НА РЕБЕНКА ---
        // Команда "Фас!": переключаем фокус драйвера на вторую вкладку
        driver.switchTo().window(ChildID);
        // Теперь драйвер видит элементы новой страницы
        System.out.println("Заголовок на дочерней вкладке: " + driver.getTitle());

        // --- ВОЗВРАТ К РОДИТЕЛЮ ---
        // Возвращаемся обратно, чтобы продолжить тест на главной странице
        driver.switchTo().window(ParentID);
        System.out.println("Заголовок после возврата: " + driver.getTitle());


        // ================================================================
        // ПОДХОД №2: Используем цикл (Удобно, когда окон много или мы не знаем их порядок)
        // ================================================================

        /* // Мы перебираем все ID из набора по очереди
        for (String winId : windowIDs) {
            // Сразу переключаемся на окно и получаем его заголовок
            String title = driver.switchTo().window(winId).getTitle();

            // Если заголовок совпадает с тем, который мы ищем (например "OrangeHRM")
            if(title.equals("OrangeHRM")){
                System.out.println("Нашли нужное окно! URL: " + driver.getCurrentUrl());
                // Здесь можно выполнить действия на этой вкладке...

                // ... и если это единственное, что нам нужно, можно закрыть его:
                // driver.close();
            }
        }
        */

        driver.quit();
    }
}

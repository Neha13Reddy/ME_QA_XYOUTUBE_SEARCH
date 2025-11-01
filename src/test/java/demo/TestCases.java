package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider { // Lets us read the data
        ChromeDriver driver;

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow testCase01 testCase02... format or what is provided in
         * instructions
         */

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();
        }

        @Test
        public void testCase01() {
                SoftAssert softAssert = new SoftAssert();

                driver.get("https://www.youtube.com/");

                String currentURL = driver.getCurrentUrl();
                softAssert.assertTrue(currentURL.contains("youtube.com"), "URL is not correct!");

                try {
                        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                        WebElement aboutLink = wait.until(
                                        ExpectedConditions.elementToBeClickable(
                                                        By.xpath("//*[@id='guide-links-primary']/a[1]")));
                        aboutLink.click();

                        WebElement message = wait.until(
                                        ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
                        System.out.println("Message on screen: " + message.getText());

                } catch (NoSuchElementException e) {
                        System.out.println("About link not found: " + e.getMessage());
                }
                softAssert.assertAll();
        }

        @Test
        public void testCase02() {
                SoftAssert softAssert = new SoftAssert();

                try {
                        driver.get("https://www.youtube.com/");

                        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("search_query")));

                        try {
                                WebElement moviesTab = driver.findElement(By.xpath(
                                                "//*[@id=\"endpoint\"]/tp-yt-paper-item[contains(., 'Movies')]"));
                                moviesTab.click();
                        } catch (NoSuchElementException e) {
                                softAssert.fail("Movies/Films tab not found");
                        }

                        WebElement topSellingSection = wait.until(
                                        ExpectedConditions.visibilityOfElementLocated(
                                                        By.xpath("//*[@id='title-container' and contains(., 'Top selling')]")));

                        try {
                                List<WebElement> arrows = topSellingSection.findElements(By.xpath(
                                                "//*[@id=\"right-arrow\"]/ytd-button-renderer/yt-button-shape/button/yt-touch-feedback-shape/div/div[2]"));

                                while (!arrows.isEmpty() && arrows.get(0).isDisplayed() && arrows.get(0).isEnabled()) {
                                        arrows.get(0).click();
                                        Thread.sleep(1000);
                                        arrows = topSellingSection.findElements(By.xpath(
                                                        "//*[@id=\"right-arrow\"]/ytd-button-renderer/yt-button-shape/button/yt-touch-feedback-shape/div/div[2]"));
                                }

                                List<WebElement> movies = topSellingSection.findElements(By.xpath(
                                                ".//ytd-grid-movie-renderer | .//ytd-movie-renderer"));

                                if (!movies.isEmpty()) {
                                        WebElement lastMovie = movies.get(movies.size() - 1);

                                        WebElement rating = lastMovie
                                                        .findElement(By.xpath(".//span[contains(@class,'rating')]"));
                                        softAssert.assertEquals(rating.getText().trim(), "A",
                                                        "Movie rating is not 'A'");

                                        WebElement category = lastMovie
                                                        .findElement(By.xpath(".//span[contains(@class,'category')]"));
                                        String catText = category.getText().trim();
                                        softAssert.assertTrue(
                                                        catText.equals("Comedy") || catText.equals("Animation")
                                                                        || catText.equals("Drama"),
                                                        "Movie category is invalid: " + catText);
                                } else {
                                        softAssert.fail("No movies found in Top Selling section after scrolling");
                                }
                        } catch (Exception e) {
                                softAssert.fail("Failed to validate last movie in Top Selling section: "
                                                + e.getMessage());
                        }

                } catch (Exception e) {
                        softAssert.fail("Test Case 02 failed due to exception: " + e.getMessage());
                } // executed succesfully code
        }

        @Test
        public void testCase03() throws InterruptedException {
                SoftAssert softAssert = new SoftAssert();

                driver.get("https://www.youtube.com/");
                Thread.sleep(5000);

                WebElement musicTab = driver.findElement(
                                By.xpath("//*[@id='endpoint']/tp-yt-paper-item[normalize-space(.)='Music']"));
                musicTab.click();
                Thread.sleep(5000);

                WebElement firstSection = driver.findElement(By.xpath("(//*[@id=\"title\"])[11]"));
                Thread.sleep(2000);

                WebElement lastPlaylist = firstSection.findElement(By.xpath(
                                "(//*[@id=\"content\"]/yt-lockup-view-model/div/a/yt-collection-thumbnail-view-model/yt-collections-stack/div/yt-thumbnail-view-model/div/img)[4]"));

                String playlistName = lastPlaylist.getText().trim();
                System.out.println("Playlist name: " + playlistName);

                String trackCountText = lastPlaylist.getText().replaceAll("[^0-9]", "");
                int trackCount = trackCountText.isEmpty() ? 0 : Integer.parseInt(trackCountText);
                System.out.println("Track count: " + trackCount);

                softAssert.assertTrue(trackCount <= 50,
                                "Playlist '" + playlistName + "' has more than 50 tracks: " + trackCount);
        }

        @Test
        public void testCase04() throws InterruptedException {
                SoftAssert softAssert = new SoftAssert();

                driver.get("https://www.youtube.com/");
                Thread.sleep(5000);
                driver.findElement(By.xpath("//*[@id='endpoint']/tp-yt-paper-item[normalize-space(.)='News']")).click();

                Thread.sleep(2000);
                List<WebElement> newsPosts = driver
                                .findElements(By.xpath(
                                                "/html/body/ytd-app/div[1]/ytd-page-manager/ytd-browse[4]/ytd-two-column-browse-results-renderer/div[1]/ytd-rich-grid-renderer/div[6]/ytd-rich-section-renderer[2]/div/ytd-rich-shelf-renderer/div[1]"));
                int sumLikes = 0;
                // got
                for (int i = 0; i < 3 && i < newsPosts.size(); i++) {
                        WebElement post = newsPosts.get(i);
                        String title = post.findElement(By.xpath(".//h3")).getText().trim();
                        String body = post.findElement(By.xpath(".//p")).getText().trim();
                        String likesText = "";
                        try {
                                likesText = post.findElement(By.xpath(".//span[contains(@class,'likes')]"))
                                                .getText().replaceAll("[^0-9]", "");
                        } catch (Exception e) {
                                likesText = "0";
                        }
                        int likes = likesText.isEmpty() ? 0 : Integer.parseInt(likesText);
                        sumLikes += likes;

                        System.out.println("Post " + (i + 1) + ":");
                        System.out.println("Title: " + title);
                        System.out.println("Body: " + body);
                        System.out.println("Likes: " + likes);
                        System.out.println("---------------------");
                }
                System.out.println("Total likes on 3 posts: " + sumLikes);
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}
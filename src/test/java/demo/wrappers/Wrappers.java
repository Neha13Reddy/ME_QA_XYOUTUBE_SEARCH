package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openxmlformats.schemas.drawingml.x2006.main.ThemeDocument;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    public static void clickAboutByLoop(List<WebElement> elements, String dropDownText) {
        try {
            for (WebElement element : elements) {
                if (element.getText().equals(dropDownText)) {
                    element.click();
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void clickRightArw(WebElement ele, ChromeDriver driver) throws InterruptedException {

        while (ele.isDisplayed()) {

            Actions act = new Actions(driver);
            act.moveToElement(ele).click().perform();
            Thread.sleep(3000);

        }
    }

    public static void compareTxt(String[] expectedVal, String actual) {
        boolean matchFound = false;
        for (String expected : expectedVal) {
            if (actual.equals(expected)) {
                System.out.println("Matched with: " + expected);
                matchFound = true;
                break;
            }
        }
        if (!matchFound) {
            System.out.println("No match found");
        }
    }

    public static void goToUrlAndWait(WebDriver driver, String url) {
        driver.get(url);
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));

    }

    public static void sendKeysWrapper(WebDriver driver, By locator, String textToSend) {
        System.out.println("Sending keys");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            WebElement textInput = driver.findElement(locator);
            textInput.clear();
            textInput.sendKeys(textToSend);
            textInput.sendKeys(Keys.ENTER);

        } catch (Exception e) {
            System.out.println("Exception Occured : " + e.getMessage());
        }
    }

    public static void clickTillUnclickable(WebDriver driver, By locator) {
        try {
            WebElement ele = driver.findElement(locator);
            while (ele.isDisplayed()) {
                ele.click();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<String> getMovieDetails(WebDriver driver, By locator) {
        List<WebElement> movieList = driver.findElements(locator);
        String movieCategory = movieList.get(movieList.size() - 1)
                .findElement(By.xpath(".//span[contains(@class,'grid-movie-renderer-metadata')]")).getText();
        System.out.println(movieCategory);
        movieCategory = movieCategory.split(" . ")[0];
        System.out.println(movieCategory);
        String movieBadge = movieList.get(movieList.size() - 1)
                .findElement(By.xpath(".//ytd-badge-supported-renderer[contains(@class,'badges')]/div[2]/p")).getText();
        System.out.println(movieBadge);
        return Arrays.asList(movieCategory, movieBadge);
    }

    public static int getMusicDetails(WebDriver driver, By locator) throws InterruptedException {
        WebElement songsParent = driver.findElement(locator);
        List<WebElement> musicList = songsParent.findElements(By.xpath(".//div[@id='content']"));
        String playListName = musicList.get(4).findElement(By.xpath(".//a[contains(@class,'wiz__title')]/span"))
                .getText();
        System.out.println("Playlist name : " + playListName);
        Thread.sleep(3000);
        String mostRightSongCount = musicList.get(4).findElement(By.xpath(".//div[@class='badge-shape-wiz__text']"))
                .getText();
        return Integer.parseInt(mostRightSongCount.split(" ")[0]);
    }

    public static void findElementAndClick(WebDriver driver, By locator) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(locator));
        wait.until(ExpectedConditions.visibilityOf(ele));
        ele.click();
        Thread.sleep(1000);
    }

    public static void findEleAndClick(WebDriver driver, WebElement we, By locator) {
        WebElement ele = we.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", ele);
        ele.click();
    }

    public static String findEleAndPrint(WebDriver driver, By locator, int eleNo) {
        WebElement ele = driver.findElements(locator).get(eleNo);
        String txt = ele.getText();
        return txt;
    }

    public static String findEleAndPrintWe(WebDriver driver, By locator, WebElement we, int elementNo) {
        WebElement ele = we.findElements(locator).get(elementNo);
        String txt = ele.getText();
        return txt;
    }

    public static long convertToNumericValue(String value) {
        value = value.trim().toUpperCase();
        char lastchar = value.charAt(value.length() - 1);
        int multiplier = 1;
        switch (lastchar) {
            case 'K':
                multiplier = 1000;
                break;
            case 'M':
                multiplier = 1000000;
                break;
            case 'B':
                multiplier = 1000000000;
                break;
            default:
                if (Character.isDigit(lastchar)) {
                    return Long.parseLong(value);
                }
                throw new IllegalArgumentException("Invalid Format:" + value);
        }

        String numericPart = value.substring(0, value.length() - 1);
        double number = Double.parseDouble(numericPart);

        return (long) (number * multiplier);
    }

    public static String findEleAndPrint(ChromeDriver driver, By xpath, String searchWord) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findEleAndPrint'");
    }

}
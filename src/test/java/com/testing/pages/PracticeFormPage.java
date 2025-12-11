package com.testing.pages;

import net.thucydides.core.pages.PageObject;

import org.jetbrains.annotations.NotNull;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PracticeFormPage extends PageObject {
    private By firstNameField = By.id("firstName");
    private By lastNameField = By.id("lastName");
    private By emailField = By.id("userEmail");
    private By mobileField = By.id("userNumber");
    private By addressField = By.id("currentAddress");
    private By submitButton = By.id("submit");
    private By modalTitle = By.id("example-modal-sizes-title-lg");
    private By tableNameValue = By.cssSelector("table tbody tr:nth-child(1) td:nth-child(2)");

    public void openPage() {
        getDriver().get("https://demoqa.com/automation-practice-form");
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript(
                "document.querySelectorAll('iframe').forEach(el => el.style.display='none');"
        );
    }

    public void enterFirstName(String name) {
        $(firstNameField).type(name);
    }

    public void enterLastName(String lastName) {
        $(lastNameField).type(lastName);
    }

    public void enterEmail(String email) {
        $(emailField).type(email);
    }

    public void enterMobile(String mobile) {
        $(mobileField).type(mobile);
    }

    public void enterAddress(String address) {
        $(addressField).type(address);
    }

    public void selectGender(@NotNull String gender) {
        String id = gender.equalsIgnoreCase("Male") ? "gender-radio-1" :
                gender.equalsIgnoreCase("Female") ? "gender-radio-2" :
                        "gender-radio-3";

        WebElement element = getDriver().findElement(By.id(id));
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("arguments[0].click();", element);
    }

    public void selectHobby(String hobby) {
        String id =
                hobby.equalsIgnoreCase("Sports") ? "hobbies-checkbox-1" :
                        hobby.equalsIgnoreCase("Reading") ? "hobbies-checkbox-2" :
                                "hobbies-checkbox-3";

        WebElement el = getDriver().findElement(By.id(id));

        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", el);
        js.executeScript("arguments[0].click();", el);
    }

    public void clickSubmit() {
        WebElement element = find(submitButton);
        JavascriptExecutor js = (JavascriptExecutor) getDriver();

        js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);

        try {
            element.click();
        } catch (Exception e) {
            js.executeScript("arguments[0].click();", element);
        }

    }

    public String getModalTitle() {
        waitForCondition().until(ExpectedConditions.visibilityOfElementLocated(modalTitle));
        return $(modalTitle).getText();
    }

    public String getSubmittedName() {
        return $(tableNameValue).getText();
    }

    public String getFieldBorderColor() {
        return $(firstNameField).getCssValue("border-color");
    }
}

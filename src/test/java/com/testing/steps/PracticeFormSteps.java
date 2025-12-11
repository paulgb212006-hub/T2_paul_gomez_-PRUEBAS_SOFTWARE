package com.testing.steps;


import com.testing.pages.PracticeFormPage;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.annotations.Steps;
import net.thucydides.core.webdriver.WebdriverManager;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.*;


public class PracticeFormSteps {
    @Managed
    WebDriver driver;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
    }

    @Steps
    PracticeFormPage formPage;

    @Given("que el usuario abre el formulario de práctica")
    public void abrirFormulario() {
        formPage.openPage();
    }

    @When("completa el campo First Name con {string}")
    public void completarNombre(String nombre) {
        formPage.enterFirstName(nombre);
    }

    @And("completa el campo Last Name con {string}")
    public void completarApellido(String apellido) {
        formPage.enterLastName(apellido);
    }

    @And("completa el campo Email con {string}")
    public void completarEmail(String email) {
        formPage.enterEmail(email);
    }

    @And("completa el campo Gender con {string}")
    public void seleccionarGenero(String gender) {
        formPage.selectGender(gender);
    }

    @And("completa el campo Mobile Number con {string}")
    public void completarMobile(String mobile) {
        formPage.enterMobile(mobile);
    }

    @And("selecciona el hobbie {string}")
    public void seleccionarHobby(String hobby) {
        formPage.selectHobby(hobby);
    }

    @And("completa el campo Current Address con {string}")
    public void completarAddress(String address) {
        formPage.enterAddress(address);
    }

    @And("hace clic en Submit")
    public void clickSubmit() {
        formPage.clickSubmit();
    }

    @Then("el formulario debe mostrar el mensaje de registro exitoso")
    public void validarModal() {
        String title = formPage.getModalTitle();
        assertEquals("Thanks for submitting the form", title,
                "El título del modal no coincide");
    }

    @After
    public  void team(){
        if (driver != null){
            driver.quit();
        }
    }




}

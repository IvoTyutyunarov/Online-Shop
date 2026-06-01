package org.example.steps;

import io.cucumber.java.en.*;
import org.example.service.AuthService;

import static org.junit.jupiter.api.Assertions.*;

public class RegistrationLoginSteps {

    private final AuthService authService = SharedContext.getAuthService();

    private boolean lastRegResult;
    private boolean lastLoginResult;

    @Given("системата е нулирана")
    public void resetSystem() {
        SharedContext.reset();
    }

    @Given("потребителят е регистриран с имейл {string} и парола {string}")
    public void preRegister(String email, String password) {
        authService.register(email, password, "Test", "User");
    }

    @Given("потребителят е влязъл с имейл {string} и парола {string}")
    public void preLogin(String email, String password) {
        authService.login(email, password);
    }

    @When("потребителят се регистрира с имейл {string}, парола {string}, име {string} и фамилия {string}")
    public void register(String email, String password, String first, String last) {
        lastRegResult = authService.register(email, password, first, last);
    }

    @When("потребителят влиза с имейл {string} и парола {string}")
    public void login(String email, String password) {
        lastLoginResult = authService.login(email, password);
    }

    @When("потребителят излиза от системата")
    public void logout() {
        authService.logout();
    }

    @Then("регистрацията е успешна")
    public void registrationSuccessful() {
        assertTrue(lastRegResult, "Очаква се успешна регистрация");
    }

    @Then("регистрацията е неуспешна")
    public void registrationFailed() {
        assertFalse(lastRegResult, "Очаква се неуспешна регистрация");
    }

    @Then("потребителят с имейл {string} съществува в системата")
    public void userExists(String email) {
        assertTrue(authService.userExists(email), "Потребителят трябва да съществува");
    }

    @Then("входът е успешен")
    public void loginSuccessful() {
        assertTrue(lastLoginResult, "Очаква се успешен вход");
    }

    @Then("входът е неуспешен")
    public void loginFailed() {
        assertFalse(lastLoginResult, "Очаква се неуспешен вход");
    }

    @Then("текущият потребител е {string}")
    public void currentUser(String email) {
        assertNotNull(authService.getLoggedInUser());
        assertEquals(email, authService.getLoggedInUser().getEmail());
    }

    @Then("няма влязъл потребител")
    public void noLoggedInUser() {
        assertFalse(authService.isLoggedIn(), "Не трябва да има влязъл потребител");
    }
}

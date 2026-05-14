package web.service;

import org.junit.Assert;
import org.junit.Test;

public class LoginServiceUnitTest {

    private static final String VALID_USERNAME = "preet";
    private static final String VALID_PASSWORD = "preet_pass";
    private static final String VALID_DOB = "2003-11-19";

    @Test
    public void shouldAllowLoginWhenAllCredentialsAreCorrect() {
        Assert.assertTrue(LoginService.login(VALID_USERNAME, VALID_PASSWORD, VALID_DOB));
    }

    @Test
    public void shouldRejectWrongUsername() {
        Assert.assertFalse(LoginService.login("wrong_user", VALID_PASSWORD, VALID_DOB));
    }

    @Test
    public void shouldRejectWrongPassword() {
        Assert.assertFalse(LoginService.login(VALID_USERNAME, "wrong_password", VALID_DOB));
    }

    @Test
    public void shouldRejectWrongDob() {
        Assert.assertFalse(LoginService.login(VALID_USERNAME, VALID_PASSWORD, "2000-01-01"));
    }

    @Test
    public void shouldRejectEmptyUsername() {
        Assert.assertFalse(LoginService.login("", VALID_PASSWORD, VALID_DOB));
    }

    @Test
    public void shouldRejectEmptyPassword() {
        Assert.assertFalse(LoginService.login(VALID_USERNAME, "", VALID_DOB));
    }

    @Test
    public void shouldRejectEmptyDob() {
        Assert.assertFalse(LoginService.login(VALID_USERNAME, VALID_PASSWORD, ""));
    }

    @Test
    public void shouldRejectNullUsername() {
        Assert.assertFalse(LoginService.login(null, VALID_PASSWORD, VALID_DOB));
    }

    @Test
    public void shouldRejectNullPassword() {
        Assert.assertFalse(LoginService.login(VALID_USERNAME, null, VALID_DOB));
    }

    @Test
    public void shouldRejectNullDob() {
        Assert.assertFalse(LoginService.login(VALID_USERNAME, VALID_PASSWORD, null));
    }

    @Test
    public void shouldAcceptCredentialsWithExtraSpaces() {
        Assert.assertTrue(LoginService.login("  preet  ", "  preet_pass  ", "  2003-11-19  "));
    }

    @Test
    public void shouldRejectAllEmptyInputs() {
        Assert.assertFalse(LoginService.login("", "", ""));
    }
}
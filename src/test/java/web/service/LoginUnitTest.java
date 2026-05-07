package web.service;

import org.junit.Assert;
import org.junit.Test;

public class LoginUnitTest {

    @Test
    public void testValidLogin() {
        Assert.assertTrue(
            LoginService.login(
                "ahsan",
                "ahsan_pass",
                "2000-01-01"));
    }

    @Test
    public void testWrongUsername() {
        Assert.assertFalse(
            LoginService.login(
                "wrong",
                "ahsan_pass",
                "2000-01-01"));
    }

    @Test
    public void testWrongPassword() {
        Assert.assertFalse(
            LoginService.login(
                "ahsan",
                "wrong",
                "2000-01-01"));
    }

    @Test
    public void testWrongDob() {
        Assert.assertFalse(
            LoginService.login(
                "ahsan",
                "ahsan_pass",
                "2001-01-01"));
    }

    @Test
    public void testNullValues() {
        Assert.assertFalse(
            LoginService.login(
                null,
                null,
                null));
    }

    @Test
    public void testEmptyValues() {
        Assert.assertFalse(
            LoginService.login(
                "",
                "",
                ""));
    }
}
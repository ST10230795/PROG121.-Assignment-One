package loginandregister;

import static junit.framework.Assert.assertEquals;
import static junit.framework.Assert.assertFalse;
import static junit.framework.Assert.assertTrue;
import org.junit.Test;

public class LoginTest {

    // ================== checkUserName ==================
    @Test
    public void testCheckUserName_Valid() {
        login login = new login("John", "Doe", "ab_", "Password1@", "+27821234567");
        assertTrue(login.checkUserName());
    }

    @Test
    public void testCheckUserName_Invalid_NoUnderscore() {
        login login = new login("John", "Doe", "abcd", "Password1@", "+27821234567");
        assertFalse(login.checkUserName());
    }

    @Test
    public void testCheckUserName_Invalid_TooLong() {
        login login = new login("John", "Doe", "abcde_", "Password1@", "+27821234567");
        assertFalse(login.checkUserName());
    }

    // ================== checkPasswordComplexity ==================
    @Test
    public void testCheckPasswordComplexity_Valid() {
        login login = new login("John", "Doe", "ab_", "Password1@", "+27821234567");
        assertTrue(login.checkPasswordComplexity());
    }

    @Test
    public void testCheckPasswordComplexity_Invalid_NoUppercase() {
        login login = new login("John", "Doe", "ab_", "password1@", "+27821234567");
        assertFalse(login.checkPasswordComplexity());
    }

    @Test
    public void testCheckPasswordComplexity_Invalid_NoNumber() {
        login login = new login("John", "Doe", "ab_", "Password@", "+27821234567");
        assertFalse(login.checkPasswordComplexity());
    }

    @Test
    public void testCheckPasswordComplexity_Invalid_NoSpecialChar() {
        login login = new login("John", "Doe", "ab_", "Password1", "+27821234567");
        assertFalse(login.checkPasswordComplexity());
    }

    // ================== checkCellPhoneNumber ==================
    @Test
    public void testCheckCellPhoneNumber_Valid() {
        login login = new login("John", "Doe", "ab_", "Password1@", "+27821234567");
        assertTrue(login.checkCellPhoneNumber());
    }

    @Test
    public void testCheckCellPhoneNumber_Invalid_WrongPrefix() {
        login login = new login("John", "Doe", "ab_", "Password1@", "0821234567");
        assertFalse(login.checkCellPhoneNumber());
    }

    @Test
    public void testCheckCellPhoneNumber_Invalid_WrongLength() {
        login login = new login("John", "Doe", "ab_", "Password1@", "+278212345");
        assertFalse(login.checkCellPhoneNumber());
    }

    // ================== registerUser ==================
    @Test
    public void testRegisterUser_Success() {
        login login = new login("John", "Doe", "ab_", "Password1@", "+27821234567");
        assertEquals("User registered successfully!", login.registerUser());
    }

    @Test
    public void testRegisterUser_InvalidUsername() {
        login login = new login("John", "Doe", "abcdef", "Password1@", "+27821234567");
        assertEquals("Username is not correctly formatted", login.registerUser());
    }

    @Test
    public void testRegisterUser_InvalidPassword() {
        login login = new login("John", "Doe", "ab_", "pass", "+27821234567");
        assertEquals("Password is not correctly formatted", login.registerUser());
    }

    @Test
    public void testRegisterUser_InvalidCellphone() {
        login login = new login("John", "Doe", "ab_", "Password1@", "0821234567");
        assertEquals("Cellphone number incorrectly formatted", login.registerUser());
    }

    // ================== loginUser ==================
    @Test
    public void testLoginUser_Valid() {
        login login = new login("John", "Doe", "ab_", "Password1@", "+27821234567");
        assertTrue(login.loginUser("ab_", "Password1@"));
    }

    @Test
    public void testLoginUser_Invalid() {
        login login = new login("John", "Doe", "ab_", "Password1@", "+27821234567");
        assertFalse(login.loginUser("ab_", "WrongPass"));
    }

    // ================== returnLoginStatus ==================
    @Test
    public void testReturnLoginStatus_Success() {
        login login = new login("John", "Doe", "ab_", "Password1@", "+27821234567");
        String expected = "Welcome John Doe, it is great to see you";
        assertEquals(expected, login.returnLoginStatus("ab_", "Password1@"));
    }

    @Test
    public void testReturnLoginStatus_Failure() {
        login login = new login("John", "Doe", "ab_", "Password1@", "+27821234567");
        String expected = "Username or password incorrect, please try again";
        assertEquals(expected, login.returnLoginStatus("ab_", "WrongPass"));
    }
}

package ddt;

import java.io.IOException;

import org.testng.annotations.Test;

public class LoginTest extends BaseClass1 {

    @Test
    public void loginTest() throws IOException {

        login();

        System.out.println("Login test executed");
    }
}
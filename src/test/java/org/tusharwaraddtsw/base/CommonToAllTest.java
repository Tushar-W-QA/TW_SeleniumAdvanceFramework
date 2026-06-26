package org.tusharwaraddtsw.base;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.tusharwaraddtsw.driver.DriverManager;

import java.io.IOException;

public class CommonToAllTest {

    @BeforeMethod
    public void setup() throws IOException {
        DriverManager.init();
    }

    @AfterMethod
    public void tearDown(){
        DriverManager.down();
    }
}

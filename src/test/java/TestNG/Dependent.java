package TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Dependent {

    @Test(priority = 1)
    void openapp() {
        Assert.assertTrue(true);
    }
    
    @Test(priority=2,dependsOnMethods= {"openapp"})
    void search() {
    	Assert.assertTrue(true);
    }
}
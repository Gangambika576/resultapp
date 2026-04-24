package pgm1;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ResultTest {

    @Test
    public void testPass() {
        Assert.assertEquals(Result.display(55), "pass");
    }

    @Test
    public void testFail() {
        Assert.assertEquals(Result.display(35), "fail");
    }

    @Test
    public void testInvalidLow() {
        Assert.assertEquals(Result.display(-5), "invalid");
    }

    @Test
    public void testInvalidHigh() {
        Assert.assertEquals(Result.display(150), "invalid");
    }
}
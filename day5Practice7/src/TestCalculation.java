import org.junit.After;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestCalculation {
    Calculation obj;
    public String a = "5";
    public String b = new String("5");

    @BeforeClass
    public static void printer()
    {
        System.out.println("Before running test class.");
    }

    @Before
    public void show()
    {
        obj = new Calculation();
    }
    @Test
    public void addCheck()
    {
        assertEquals(10,obj.add(2,8));

    }
    @Test
    public void diffCheck()
    {
        assertFalse((7) != obj.diff(8,1));
    }
    @After
    public void outside()
    {
        System.out.println("Test cases are running...");
    }
    @Test
    public void referCheck()
    {
        assertEquals(a,b);
    }
}
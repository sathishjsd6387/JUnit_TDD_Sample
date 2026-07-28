import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class CalculatorTest {
    Calculator c=new Calculator();

    @Test void divideNormal(){ assertEquals(5,c.divide(10,2)); }
    @Test void divideFraction(){ assertEquals(2.5,c.divide(5,2)); }
    @Test void divideByZero(){ assertThrows(IllegalArgumentException.class,()->c.divide(10,0)); }

    @Test void multiplyPositive(){ assertEquals(20,c.multiply(4,5)); }
    @Test void multiplyNegative(){ assertEquals(-12,c.multiply(-3,4)); }
}

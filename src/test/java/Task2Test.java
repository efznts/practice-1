import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Task2Test {
    @Test
    public void testZero() {
        assertEquals(-1.0, Task2.calculate(0), 0);
    }

    @Test
    public void testHalf() {
        assertEquals(0.2358, Task2.calculate(0.5), 0.0001);
    }
}

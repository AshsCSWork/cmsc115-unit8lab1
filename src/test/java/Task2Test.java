

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Task2Test {
    @Test void mixed()    { assertEquals(6, BuggyProgram.sumEvenNumbers(new int[]{1, 2, 3, 4})); }
    @Test void noEvens()  { assertEquals(0, BuggyProgram.sumEvenNumbers(new int[]{1, 3, 5})); }
    @Test void empty()    { assertEquals(0, BuggyProgram.sumEvenNumbers(new int[]{})); }
}
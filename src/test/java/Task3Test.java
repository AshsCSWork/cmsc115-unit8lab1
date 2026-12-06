

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Task3Test {
    @Test void basic()    { assertEquals(15, BuggyProgram.sumRange(1, 5)); }
    @Test void single()   { assertEquals(3, BuggyProgram.sumRange(3, 3)); }
    @Test void negative() { assertEquals(0, BuggyProgram.sumRange(-2, 2)); }
}

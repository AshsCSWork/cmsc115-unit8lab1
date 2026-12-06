

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Task1Test {
    @Test void exceeds()   { assertEquals("Exceeds", BuggyProgram.getGrade(95)); }
    @Test void exceeds90() { assertEquals("Exceeds", BuggyProgram.getGrade(90)); }
    @Test void meets()     { assertEquals("Meets", BuggyProgram.getGrade(85)); }
    @Test void meets80()   { assertEquals("Meets", BuggyProgram.getGrade(80)); }
    @Test void notMeet()   { assertEquals("Does Not Meet", BuggyProgram.getGrade(79)); }
}
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GradeBookTester {

    private GradeBook book1;
    private GradeBook book2;

    @BeforeEach
    void setUp() throws Exception {
        book1 = new GradeBook(5);
        book2 = new GradeBook(5);

        book1.addScore(90);
        book1.addScore(80);
        book1.addScore(70);

        book2.addScore(85);
        book2.addScore(75);
    }

    @AfterEach
    void tearDown() throws Exception {
        book1 = null;
        book2 = null;
    }

    @Test
    void testAddScore() {
        assertTrue(book1.toString().equals("90.0 80.0 70.0"));
        assertTrue(book2.toString().equals("85.0 75.0"));
        assertEquals(3, book1.getScoreSize());
        assertEquals(2, book2.getScoreSize());
    }

    @Test
    void testSum() {
        assertEquals(240.0, book1.sum(), 0.001);
        assertEquals(160.0, book2.sum(), 0.001);
    }

    @Test
    void testMinimum() {
        assertEquals(70.0, book1.minimum(), 0.001);
        assertEquals(75.0, book2.minimum(), 0.001);
    }

    @Test
    void testFinalScore() {
        // book1: sum 240, minimum 70 → finalScore 170
        assertEquals(170.0, book1.finalScore(), 0.001);
        // book2: sum 160, minimum 75 → finalScore 85
        assertEquals(85.0, book2.finalScore(), 0.001);
    }

    @Test
    void testGetScoreSize() {
        assertEquals(3, book1.getScoreSize());
        assertEquals(2, book2.getScoreSize());
    }

    @Test
    void testToString() {
        assertEquals("90.0 80.0 70.0", book1.toString());
        assertEquals("85.0 75.0", book2.toString());
    }
}

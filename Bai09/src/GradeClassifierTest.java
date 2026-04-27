import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GradeClassifierTest {

    @Test
    public void testClassifyGrade() {
        assertEquals("Yeu", GradeClassifier.classifyGrade(0.0), "Bien 0.0");
        assertEquals("Yeu", GradeClassifier.classifyGrade(4.9), "Gan 5.0");
        
        assertEquals("Trung binh", GradeClassifier.classifyGrade(5.0), "Bien 5.0");
        assertEquals("Kha", GradeClassifier.classifyGrade(6.5), "Bien 6.5");
        assertEquals("Gioi", GradeClassifier.classifyGrade(8.0), "Bien 8.0");
        
        assertEquals("Gioi", GradeClassifier.classifyGrade(10.0), "Bien 10.0");
    }

    @Test
    public void testExceptions() {
        IllegalArgumentException exLow = assertThrows(IllegalArgumentException.class, () -> {
            GradeClassifier.classifyGrade(-0.1);
        });
        assertTrue(exLow.getMessage().contains("GPA khong hop le: -0.1"));

        IllegalArgumentException exHigh = assertThrows(IllegalArgumentException.class, () -> {
            GradeClassifier.classifyGrade(10.1);
        });
        assertTrue(exHigh.getMessage().contains("GPA khong hop le: 10.1"));
    }
}
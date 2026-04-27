import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class MathUtilsTest {

    @BeforeAll
    public static void setUpAll() {
        System.out.println("=== Bat dau chay MathUtilsTest ===");
    }

    @AfterAll
    public static void tearDownAll() {
        System.out.println("=== Ket thuc ===");
    }

    @Test
    @DisplayName("Kiem thu ham max voi EP va BVA")
    public void testMax() {
        assertEquals(5, MathUtils.max(5, 3), "Loi khi a > b");
        assertEquals(4, MathUtils.max(4, 4), "Loi khi a = b");
        assertEquals(7, MathUtils.max(2, 7), "Loi khi a < b");
        assertEquals(Integer.MAX_VALUE, MathUtils.max(Integer.MAX_VALUE, 0), "Loi bien MAX");
        assertEquals(0, MathUtils.max(Integer.MIN_VALUE, 0), "Loi bien MIN");
        assertEquals(Integer.MAX_VALUE, MathUtils.max(Integer.MAX_VALUE, Integer.MIN_VALUE), "Loi 2 bien");
    }

    @Test
    @DisplayName("Kiem thu ham divide voi EP hop le")
    public void testDivide() {
        assertEquals(2, MathUtils.divide(10, 5), "Loi khi b > 0");
        assertEquals(-2, MathUtils.divide(10, -5), "Loi khi b < 0");
    }

    @Test
    @DisplayName("Kiem thu ham divide nem ngoai le khi chia cho 0")
    public void testDivideByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            MathUtils.divide(10, 0);
        });
        assertEquals("Divider must not be zero", exception.getMessage());
    }
}
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {
    private BankAccount account;

    // Reset tài khoản về 500.0 trước mỗi phương thức @Test
    @BeforeEach
    public void setUp() {
        account = new BankAccount("123456", "Nguyen Van A", 500.0);
    }

    // --- Tests cho deposit() ---
    @Test
    public void testDepositInvalidAmount() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-0.01));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0.0));
    }

    @Test
    public void testDepositValidAmount() {
        account.deposit(0.01);
        assertEquals(500.01, account.getBalance(), 0.001);
        
        account.deposit(99.99);
        assertEquals(600.0, account.getBalance(), 0.001);
    }

    // --- Tests cho withdraw() ---
    @Test
    public void testWithdrawInvalidAmount() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-0.01));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0.0));
    }

    @Test
    public void testWithdrawSuccessful() {
        boolean result = account.withdraw(200.0);
        assertTrue(result);
        assertEquals(300.0, account.getBalance());

        // Rút hết sạch tiền (Biên)
        assertTrue(account.withdraw(300.0));
        assertEquals(0.0, account.getBalance());
    }

    @Test
    public void testWithdrawInsufficientBalance() {
        boolean result = account.withdraw(500.01);
        assertFalse(result);
        assertEquals(500.0, account.getBalance()); // Số dư không đổi
    }

    // --- Test tính nhất quán theo trình tự (Sequence Test) ---
    @Test
    public void testAccountSequenceConsistency() {
        // 1. Khởi tạo tài khoản mới với số dư 0
        BankAccount seqAccount = new BankAccount("999", "Tester", 0.0);
        assertEquals(0.0, seqAccount.getBalance());

        // 2. Nạp 500
        seqAccount.deposit(500.0);
        assertEquals(500.0, seqAccount.getBalance());

        // 3. Rút 200 (Thành công)
        boolean withdraw1 = seqAccount.withdraw(200.0);
        assertTrue(withdraw1);
        assertEquals(300.0, seqAccount.getBalance());

        // 4. Rút 400 (Thất bại)
        boolean withdraw2 = seqAccount.withdraw(400.0);
        assertFalse(withdraw2);

        // 5. Kiểm tra số dư cuối cùng phải là 300
        assertEquals(300.0, seqAccount.getBalance());
    }
}
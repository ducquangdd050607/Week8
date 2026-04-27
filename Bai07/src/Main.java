public class Main {
    public static void main(String[] args) {
        printEquivalencePartitions();
        printBoundaryValueAnalysis();
        printCombinatorialTesting();
    }

    private static void printEquivalencePartitions() {
        System.out.println("Cau 1 & 2: Phan tich Lop tuong duong (EP) cho 'price'");
        System.out.println("----------------------------------------------------------");
        System.out.println("- Lop khong hop le: price < 0");
        System.out.println("  -> Test Case dai dien: price = -10.0, memberType = \"VIP\" => Ket qua: Bao loi");
        System.out.println("- Lop hop le 1: 0 <= price < 100");
        System.out.println("  -> Test Case dai dien: price = 50.0, memberType = \"GUEST\" => Ket qua: Giam 0%");
        System.out.println("- Lop hop le 2: price >= 100");
        System.out.println("  -> Test Case dai dien: price = 150.0, memberType = \"MEMBER\" => Ket qua: Giam 10%");
        System.out.println();
    }

    private static void printBoundaryValueAnalysis() {
        System.out.println("Cau 3: Phan tich Gia tri bien (BVA) cho 'price' (Buoc = 0.01)");
        System.out.println("----------------------------------------------------------");
        System.out.println("* Tai bien 0:");
        System.out.println("  - min- (Ngay duoi bien): -0.01  => Ket qua: Bao loi");
        System.out.println("  - min  (Tai bien)      : 0.0    => Ket qua: Hop le (nhanh < 100)");
        System.out.println("  - min+ (Ngay tren bien): 0.01   => Ket qua: Hop le (nhanh < 100)");
        System.out.println("* Tai bien 100:");
        System.out.println("  - max- (Ngay duoi bien): 99.99  => Ket qua: Hop le (nhanh < 100)");
        System.out.println("  - max  (Tai bien)      : 100.0  => Ket qua: Hop le (nhanh >= 100)");
        System.out.println("  - max+ (Ngay tren bien): 100.01 => Ket qua: Hop le (nhanh >= 100)");
        System.out.println();
    }

    private static void printCombinatorialTesting() {
        System.out.println("Cau 4: Thiet ke Test Case To hop 2 bien (2-way Combinatorial)");
        System.out.println("----------------------------------------------------------");
        System.out.printf("%-5s | %-12s | %-12s | %-15s\n", "TC", "Price", "Member Type", "Ket qua");
        System.out.println("----------------------------------------------------------");
        
        System.out.printf("%-5s | %-12s | %-12s | %-15s\n", "TC01", "50 (< 100)", "GUEST", "Giam 0%");
        System.out.printf("%-5s | %-12s | %-12s | %-15s\n", "TC02", "50 (< 100)", "MEMBER", "Giam 5%");
        System.out.printf("%-5s | %-12s | %-12s | %-15s\n", "TC03", "50 (< 100)", "VIP", "Giam 15%");
        System.out.printf("%-5s | %-12s | %-12s | %-15s\n", "TC04", "50 (< 100)", "OTHER", "Bao loi");
        
        System.out.printf("%-5s | %-12s | %-12s | %-15s\n", "TC05", "150 (>= 100)", "GUEST", "Giam 0%");
        System.out.printf("%-5s | %-12s | %-12s | %-15s\n", "TC06", "150 (>= 100)", "MEMBER", "Giam 10%");
        System.out.printf("%-5s | %-12s | %-12s | %-15s\n", "TC07", "150 (>= 100)", "VIP", "Giam 20%");
        System.out.printf("%-5s | %-12s | %-12s | %-15s\n", "TC08", "150 (>= 100)", "OTHER", "Bao loi");
        
        System.out.printf("%-5s | %-12s | %-12s | %-15s\n", "TC09", "-10 (< 0)", "GUEST", "Bao loi");
        System.out.printf("%-5s | %-12s | %-12s | %-15s\n", "TC10", "-10 (< 0)", "MEMBER", "Bao loi");
        System.out.printf("%-5s | %-12s | %-12s | %-15s\n", "TC11", "-10 (< 0)", "VIP", "Bao loi");
        System.out.printf("%-5s | %-12s | %-12s | %-15s\n", "TC12", "-10 (< 0)", "OTHER", "Bao loi");
        System.out.println();
    }
}
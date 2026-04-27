public class PayrollService {
    // Vẫn nhờ AI đưa ra tên hằng, chứ để mỗi số ai biết rate gì mà đặt tên :v
    private static final double SOCIAL_INSURANCE_RATE = 0.08;
    private static final double HEALTH_INSURANCE_RATE = 0.015;
    private static final double PERSONAL_DEDUCTION = 11_000_000;
    private static final double TAX_BRACKET_1 = 5_000_000;
    private static final double TAX_BRACKET_2 = 10_000_000;
    private static final double TAX_RATE_TIER_1 = 0.05;
    private static final double TAX_RATE_TIER_2 = 0.10;
    private static final double BASE_TAX_TIER_2 = 250_000;
    private static final double BASE_TAX_TIER_3 = 750_000;

    public void printPayroll(String name, double baseSalary, int workDays, int totalDays, double taxRate,
            double bonus) {
        System.out.println("=== BẢNG LƯƠNG (ĐÃ REFACTOR) ===");
        System.out.println("Nhân viên: " + name);

        double actualSalary = calculateActualSalary(baseSalary, workDays, totalDays);
        double insurance = calculateInsurance(actualSalary);
        double tax = calculateTax(actualSalary, insurance, taxRate);
        double netSalary = calculateNetSalary(actualSalary, insurance, tax, bonus);

        System.out.println("Lương cơ bản: " + baseSalary);
        System.out.println("Ngày công: " + workDays + "/" + totalDays);
        System.out.println("Lương thực tế: " + actualSalary);
        System.out.println("Bảo hiểm: " + insurance);
        System.out.println("Thuế TNCN: " + tax);
        System.out.println("Thưởng: " + bonus);
        System.out.println("Thực nhận: " + netSalary);
    }

    private double calculateActualSalary(double baseSalary, int workDays, int totalDays) {
        return baseSalary * workDays / totalDays;
    }

    private double calculateInsurance(double actualSalary) {
        double socialInsurance = actualSalary * SOCIAL_INSURANCE_RATE;
        double healthInsurance = actualSalary * HEALTH_INSURANCE_RATE;
        return socialInsurance + healthInsurance;
    }

    private double calculateTax(double actualSalary, double insurance, double taxRate) {
        double taxableIncome = actualSalary - insurance - PERSONAL_DEDUCTION;

        if (taxableIncome <= 0) {
            return 0;
        }

        if (taxableIncome <= TAX_BRACKET_1) {
            return taxableIncome * TAX_RATE_TIER_1;
        } else if (taxableIncome <= TAX_BRACKET_2) {
            return BASE_TAX_TIER_2 + (taxableIncome - TAX_BRACKET_1) * TAX_RATE_TIER_2;
        } else {
            return BASE_TAX_TIER_3 + (taxableIncome - TAX_BRACKET_2) * taxRate;
        }
    }

    private double calculateNetSalary(double actualSalary, double insurance, double tax, double bonus) {
        return actualSalary - insurance - tax + bonus;
    }


    // Hàm ban đầu để đối chiếu
    public void printPayrollA(String name, double baseSalary, int workDays, int totalDays, double taxRate, double bonus) {
        System.out.println("=== BẢNG LƯƠNG ===");
        System.out.println("Nhân viên: " + name);

        double actualSalary = baseSalary * workDays / totalDays;

        double insurance = actualSalary * 0.08 + actualSalary * 0.015;

        double taxableIncome = actualSalary - insurance - 11000000;
        double tax = 0;
        if (taxableIncome > 0) {
            if (taxableIncome <= 5000000)
                tax = taxableIncome * 0.05;
            else if (taxableIncome <= 10000000)
                tax = 250000 + (taxableIncome - 5000000) * 0.10;
            else
                tax = 750000 + (taxableIncome - 10000000) * taxRate;
        }

        double netSalary = actualSalary - insurance - tax + bonus;

        System.out.println("Lương cơ bản: " + baseSalary);
        System.out.println("Ngày công: " + workDays + "/" + totalDays);
        System.out.println("Lương thực tế: " + actualSalary);
        System.out.println("Bảo hiểm: " + insurance);
        System.out.println("Thuế TNCN: " + tax);
        System.out.println("Thưởng: " + bonus);
        System.out.println("Thực nhận: " + netSalary);
    }
}

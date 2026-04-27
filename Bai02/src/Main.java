public class Main {
    public static void main(String[] args) {
        PayrollService service = new PayrollService();

        String name = "Duong Dinh Duc Quang";
        double baseSalary = 30_000_000;
        int workDays = 22;
        int totalDays = 22;
        double taxRate = 0.15;
        double bonus = 5_000_000;

        service.printPayrollA(name, baseSalary, workDays, totalDays, taxRate, bonus);
        System.out.println();
        service.printPayroll(name, baseSalary, workDays, totalDays, taxRate, bonus);
    }
}
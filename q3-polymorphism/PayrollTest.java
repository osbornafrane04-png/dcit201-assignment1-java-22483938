// Name: Afrane Osborn | ID: 22483938 | Question 3: Polymorphism Test

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Kwame Boateng", "S001", 4500.0),
            new HourlyEmployee("Efua Mensah", "H002", 25.0, 170.0),
            new CommissionEmployee("Kojo Antwi", "C003", 2000.0, 15000.0, 0.08),
            new Intern("Afrane Osborn", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("  -> " + Payroll.describe(e));
        }

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus (10%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));
    }
}
    


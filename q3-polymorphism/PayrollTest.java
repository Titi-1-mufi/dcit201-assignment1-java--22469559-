//Nantogmah Mufida Maltiti
//22469559
// QUESTION 4
public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {

                new Employee("Ama", "ST001", 5000),

                new HourlyEmployee("Kojo", "ST002", 25, 180),

                new CommissionEmployee("Abena", "ST003",
                        2000, 10000, 0.05),

                new Intern("Kofi", "ST004")
        };

        System.out.println(" STAFF DETAILS ");

        for (Employee employee : staff) {

            System.out.println(employee);

        }

        System.out.println("\n TOTAL PAYROLL ");

        System.out.println("Total Payroll: GHS "
                + Payroll.totalPayroll(staff));

        System.out.println("\n BONUS CALCULATION ");

        System.out.println("10% Bonus: GHS "
                + Payroll.calculateBonus(staff[0]));

        System.out.println("15% Bonus: GHS "
                + Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n EMPLOYEE DESCRIPTIONS ");

        for (Employee employee : staff) {

            System.out.println(Payroll.describe(employee));
        }
    }
}
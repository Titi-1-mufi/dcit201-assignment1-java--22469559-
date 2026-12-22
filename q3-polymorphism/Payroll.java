//Nantogmah Mufida Maltit
//22469559
//question 3
public class Payroll {

    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }


    public static double calculateBonus(Employee e) {

        return e.calculatePay() * 0.10;
    }


    public static double calculateBonus(Employee e, double percent) {

        return e.calculatePay() * (percent / 100);
    }


    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee) {

            HourlyEmployee hourly = (HourlyEmployee) e;

            return hourly.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";

        } else if (e instanceof CommissionEmployee) {

            CommissionEmployee commission =
                    (CommissionEmployee) e;

            return commission.getName() + " sold GHS "
                    + commission.getSalesTotal() + ".";

        } else if (e instanceof Intern) {

            return e.getName()
                    + " is on a fixed stipend of GHS 1200.";

        } else {

            return e.getName()
                    + " is on a fixed monthly salary of GHS "
                    + e.calculatePay() + ".";
        }
    }
}

import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// Immutable class for company name
final class Company {
    private final String name;

    public Company(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

// Sealed class for salary calculation
sealed class SalaryCalculator permits test2 {

    public int calculateSalary(int salary, int days, int leave) {
        int dailySalary = salary / days;
        int workingDays = days - leave;

        return dailySalary * workingDays;
    }
}

public final class test2 extends SalaryCalculator {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        Company company = new Company("HCL Technologies");

        System.out.println("Company Name: " + company.getName());

        System.out.print("Enter monthly salary: ");
        int salary = sc.nextInt();

        int[] days = {
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
        };

        String[] months = {
            "January", "February", "March", "April",
            "May", "June", "July", "August",
            "September", "October", "November", "December"
        };

        ExecutorService executor = Executors.newSingleThreadExecutor();

        test2 calculator = new test2();

        int annualSalary = 0;

        for (int i = 0; i < 12; i++) {

            System.out.print("Enter leave days in " + months[i] + ": ");

            int leave = sc.nextInt();

            if (leave < 0 || leave > days[i]) {
                System.out.println("Invalid leave days!");
                executor.shutdown();
                sc.close();
                return;
            }

            int month = i;

            Callable<Integer> task = () -> {
                Thread.sleep(1000);

                if (leave == 0) {
                    return salary;
                }

                return calculator.calculateSalary(salary, days[month], leave);
            };

            Future<Integer> future = executor.submit(task);

            int monthlySalary = future.get();

            System.out.println(months[i] + " Salary after leave: " + monthlySalary);

            annualSalary += monthlySalary;
        }

        System.out.println("\nCompany: " + company.getName());
        System.out.println("Annual Salary: " + annualSalary);

        executor.shutdown();
        sc.close();
    }
}
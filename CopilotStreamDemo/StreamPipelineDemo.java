import java.util.List;
import java.util.stream.Collectors;

public class StreamPipelineDemo {
    public static void main(String[] args) {
        List<Integer> employeeSalaries = List.of(30000, 60000, 45000, 80000, 55000);

        List<Integer> updatedSalaries = employeeSalaries.stream()
                // filter keeps only salaries greater than 50000.
                .filter(salary -> salary > 50000)
                // map increases each remaining salary by 10%.
                .map(salary -> salary + salary / 10)
                // sorted arranges the updated salaries in ascending order.
                .sorted()
                // collect gathers the stream results into a List.
                .collect(Collectors.toList());

        System.out.println(updatedSalaries);
    }
}

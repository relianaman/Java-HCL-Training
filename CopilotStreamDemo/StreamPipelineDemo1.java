import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class StreamPipelineDemo1 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter student marks (0-100), separated by spaces: ");
            String markInput = scanner.nextLine().trim();
            
            List<Integer> studentMarks = markInput.isEmpty()
                    ? List.of()
                    : Arrays.stream(markInput.split("\\s+"))
                            .map(Integer::parseInt)
                            .toList();
            
            if (studentMarks.stream().anyMatch(mark -> mark < 0 || mark > 100)) {
                throw new IllegalArgumentException("Marks must be between 0 and 100.");
            }
            
            List<String> passingGrades = studentMarks.stream()
                    .filter(mark -> mark >= 40)
                    .sorted()
                    .map(mark -> mark + " -> " + (mark >= 90 ? "A" : "Pass"))
                    .toList();
            
            System.out.println("Passing grades: " + passingGrades);
        }
    }
}

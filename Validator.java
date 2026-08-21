import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Validator {
    public static void main(String[] args) {
        String file = "src/mock_data.csv";
        int totalRecords = 0;
        int passed = 0;
        int failed = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            br.readLine(); // Skip the header row

            System.out.println("--- QA Execution Report ---");

            while ((line = br.readLine()) != null) {
                totalRecords++;
                String[] data = line.split(",", -1); // -1 ensures empty emails are captured

                String id = data[0];
                String email = data[1];
                double amount = Double.parseDouble(data[2]);

                // QA Boundary & Negative Validation Rules
                if (email.isEmpty()) {
                    System.out.println("Row " + id + " FAILED: Missing Email Address");
                    failed++;
                } else if (amount <= 0) {
                    System.out.println("Row " + id + " FAILED: Invalid Boundary Amount (" + amount + ")");
                    failed++;
                } else {
                    passed++;
                }
            }

            System.out.println("---------------------------");
            System.out.println("Total Processed: " + totalRecords + " | Passed: " + passed + " | Failed: " + failed);

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}

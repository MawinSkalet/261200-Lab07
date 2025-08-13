import java.util.Scanner;

public class StudentGrades {

    public static double calculateAverage(int[] scores) {
        if (scores == null) {
            throw new IllegalArgumentException("Scores array cannot be null.");
        }
        if (scores.length == 0) {
            throw new IllegalArgumentException("Scores array cannot be empty.");
        }

        long sum = 0; // long to guard against overflow if many items
        for (int s : scores) {
            if (s < 0) {
                throw new IllegalArgumentException("Score cannot be less than 0.");
            }
            if (s > 100) {
                throw new IllegalArgumentException("Score cannot be greater than 100.");
            }
            sum += s;
        }

        double average = sum / (double) scores.length;

        // Part 2: custom grading rule
        if (average < 40.0) {
            throw new FailedSignificantlyException(
                    "Student average is " + average + ", which is a significant failure."
            );
        }

        return average;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter scores (comma-separated): ");
            String line = scanner.nextLine();

            // Treat blank input as "empty scores" to match the required message
            if (line.trim().isEmpty()) {
                // This call intentionally throws the required IllegalArgumentException
                calculateAverage(new int[0]);
                return; // unreachable, but makes intent explicit
            }

            String[] parts = line.split(",");
            int[] scores = new int[parts.length];

            for (int i = 0; i < parts.length; i++) {
                String token = parts[i].trim();
                // May throw NumberFormatException if non-numeric; handled below
                scores[i] = Integer.parseInt(token);
            }

            double avg = calculateAverage(scores);
            System.out.println("Average score: " + avg);

        } catch (NumberFormatException e) {
            // Matches example: includes the offending token via e.getMessage()
            System.out.println("Invalid input: Please enter a valid number for scores. " + e.getMessage());
        } catch (FailedSignificantlyException e) {
            System.out.println("Significant Failure: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Grade calculation process concluded.");
        }
    }
}

import java.util.Scanner;

public class LastnameQuizScore {

    public static void main(String[] args) {
        // Initialize variables to keep track of the sum of scores, number of scores, 
        // highest score, and lowest score
        double sumOfScores = 0;
        int numberOfScores = 0;
        double highestScore = Double.NEGATIVE_INFINITY;
        double lowestScore = Double.POSITIVE_INFINITY;

        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter quiz scores until a sentinel value of -1 is entered
        System.out.println("Enter quiz scores (enter -1 to stop):");
        while (true) {
            System.out.print("Score: ");
            double score = scanner.nextDouble();

            // Check if the user wants to stop entering scores
            if (score == -1) {
                break;
            }

            // Check if the score is valid (between 0 and 100)
            if (score < 0 || score > 100) {
                System.out.println("Invalid score. Please enter a score between 0 and 100.");
                continue;
            }

            // Update the sum of scores, number of scores, highest score, and lowest score
            sumOfScores += score;
            numberOfScores++;
            highestScore = Math.max(highestScore, score);
            lowestScore = Math.min(lowestScore, score);
        }

        // Close the Scanner object
        scanner.close();

        // Check if any scores were entered
        if (numberOfScores == 0) {
            System.out.println("No scores were entered.");
        } else {
            // Calculate the average score
            double averageScore = sumOfScores / numberOfScores;

            // Display the results
            System.out.println("\nResults:");
            System.out.println("Number of scores: " + numberOfScores);
            System.out.println("Highest score: " + highestScore);
            System.out.println("Lowest score: " + lowestScore);
            System.out.printf("Average score: %.2f%n", averageScore);
        }
    }
}

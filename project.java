import java.util.Scanner;
class QuizApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Questions
        String[] questions = {
            "1. Who developed Java?",
            "2. Which keyword is used to inherit a class in Java?",
            "3. Which method is the starting point of Java?",
            "4. Which data type is used to store decimal values?",
            "5. Which package contains the Scanner class?"
        };

        // Options
        String[][] options = {
            {"A. James Gosling", "B. Dennis Ritchie",
             "C. Bjarne Stroustrup", "D. Guido van Rossum"},

            {"A. implements", "B. extends",
             "C. inherits", "D. super"},

            {"A. start()", "B. run()",
             "C. main()", "D. execute()"},

            {"A. int", "B. char",
             "C. boolean", "D. double"},

            {"A. java.io", "B. java.util",
             "C. java.lang", "D. java.sql"}
        };

        // Correct answers
        char[] answers = {'A', 'B', 'C', 'D', 'B'};

        int score = 0;

        System.out.println("================================");
        System.out.println("       QUIZ APPLICATION");
        System.out.println("================================");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // Display questions
        for (int i = 0; i < questions.length; i++) {

            System.out.println("\n" + questions[i]);

            for (int j = 0; j < 4; j++) {
                System.out.println(options[i][j]);
            }

            // Input validation
            while (true) {
                try {
                    System.out.print("Enter your answer (A/B/C/D): ");
                    String input = sc.nextLine().trim().toUpperCase();

                    if (input.length() != 1 ||
                        "ABCD".indexOf(input.charAt(0)) == -1) {
                        throw new IllegalArgumentException(
                            "Please enter A, B, C or D."
                        );
                    }

                    char userAnswer = input.charAt(0);

                    if (userAnswer == answers[i]) {
                        System.out.println("Correct Answer!");
                        score++;
                    } else {
                        System.out.println("Wrong Answer!");
                        System.out.println(
                            "Correct answer is: " + answers[i]
                        );
                    }

                    break;

                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            }
        }

        // Calculate percentage
        double percentage =
            (score * 100.0) / questions.length;

        // Display final result
        System.out.println("\n================================");
        System.out.println("          QUIZ RESULT");
        System.out.println("================================");

        System.out.println("Student Name : " + name);
        System.out.println("Total Questions : " + questions.length);
        System.out.println("Correct Answers : " + score);
        System.out.println("Wrong Answers : " +
                           (questions.length - score));

        System.out.println("Total Score : " + score +
                           "/" + questions.length);

        System.out.printf("Percentage : %.2f%%\n", percentage);

        if (percentage >= 80) {
            System.out.println("Result: Excellent!");
        } else if (percentage >= 60) {
            System.out.println("Result: Very Good!");
        } else if (percentage >= 40) {
            System.out.println("Result: Good!");
        } else {
            System.out.println("Result: Needs Improvement!");
        }

        System.out.println("================================");
        System.out.println("     THANK YOU FOR PLAYING!");
        System.out.println("================================");

        sc.close();
    }
}
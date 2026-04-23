import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class NayanAI {
    private enum QuestionState {
        NORMAL,
        ASKED_LANGUAGE,
        ASKED_PROJECT
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        QuestionState state = QuestionState.NORMAL;

        System.out.println("Welcome to Nayan AI, your rule-based assistant!");
        System.out.println("I can greet you, tell the exact date and time, and ask questions back.");
        System.out.println("Try saying: hi, hello, what is your name, time, date, help, or exit.");

        while (true) {
            System.out.print ("You: ");
            String userInput = scanner.nextLine().trim().toLowerCase();

            if (state == QuestionState.ASKED_LANGUAGE) {
                handleLanguageAnswer(userInput);
                state = QuestionState.ASKED_PROJECT;
                continue;
            }

            if (state == QuestionState.ASKED_PROJECT) {
                handleProjectAnswer(userInput);
                state = QuestionState.NORMAL;
                continue;
            }

            if (userInput.equals("hi") || userInput.equals("hello") || userInput.equals("hey")) {
                System.out.println("Nayan AI: Hello! I am Nayan AI.");
                System.out.println("Nayan AI: What is your favorite programming language, Java or Python?");
                state = QuestionState.ASKED_LANGUAGE;
            } else if (userInput.equals("how are you") || userInput.equals("how are you?")) {
                System.out.println("Nayan AI: I am doing well, thank you.");
                System.out.println("Nayan AI: Are you working on a coding project today?");
                state = QuestionState.ASKED_PROJECT;
            } else if (userInput.equals("what is your name") || userInput.equals("who are you") || userInput.equals ("your name")) {
                System.out.println("Nayan AI: My name is Nayan AI. I am a simple rule-based chatbot.");
            } else if (userInput.contains("time") || userInput.contains("date")) {
                System.out.println("Nayan AI: " + getCurrentDateTime());
            } else if (userInput.equals("what can you do") || userInput.equals("help")) {
                System.out.println("Nayan AI: I can answer greetings, share the exact date and time, ask you follow-up questions, and exit when you say 'bye' or 'exit'.");
            } else if (userInput.equals("bye") || userInput.equals("exit") || userInput.equals("quit")) {
                System.out.println("Nayan AI: Goodbye! It was nice talking with you.");
                break;
            } else if (userInput.equals("thanks") || userInput.equals("thank you")) {
                System.out.println("Nayan AI: You're welcome!");
            } else {
                System.out.println("Nayan AI: Sorry, I don't understand that yet.");
                System.out.println("Nayan AI: Please try 'hello', 'time', 'date', or 'help'.");
            }
        }

        scanner.close();
    }

    private static void handleLanguageAnswer(String userInput) {
        if (userInput.contains("java")) {
            System.out.println("Nayan AI: Java is a great choice for software development.");
        } else if (userInput.contains("python")) {
            System.out.println("Nayan AI: Python is excellent for rapid prototyping and AI experiments.");
        } else {
            System.out.println("Nayan AI: That sounds interesting! Every language has its strengths.");
        }
    }

    private static void handleProjectAnswer(String userInput) {
        if (userInput.contains("yes") || userInput.contains("y")) {
            System.out.println("Nayan AI: Great! Keep going and let me know if you need any help.");
        } else if (userInput.contains("no") || userInput.contains("not")) {
            System.out.println("Nayan AI: No problem. You can use this time to learn something new.");
        } else {
            System.out.println("Nayan AI: That is fine. A little break can be useful too.");
        }
    }

    private static String getCurrentDateTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy 'at' hh:mm a");
        return "The current date and time is: " + now.format(formatter);
    }
}

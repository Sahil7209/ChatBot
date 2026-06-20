import java.util.Scanner;

public class Chatbot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Chatbot: Hello! Type 'bye' to exit.");

        while (true) {
            System.out.print("You: ");
            String userInput = sc.nextLine().toLowerCase();

            if (userInput.contains("hi") || userInput.contains("hello")) {
                System.out.println("Chatbot: Hi there! How can I help you?");
            }
            else if (userInput.contains("how are you")) {
                System.out.println("Chatbot: I'm doing great! Thanks for asking.");
            }
            else if (userInput.contains("your name")) {
                System.out.println("Chatbot: I'm a simple rule-based chatbot.");
            }
            else if (userInput.contains("help")) {
                System.out.println("Chatbot: I can answer basic questions and greetings.");
            }
             else if (userInput.contains("what is java")) {
                System.out.println("Chatbot: Java is a high-level object oriented programming language.");
            }
            else if (userInput.contains("weather")) {
                System.out.println("Chatbot: Sorry, I don't have real-time weather information.");
            }
            else if (userInput.equals("bye")) {
                System.out.println("Chatbot: Goodbye! Have a nice day.");
                break;
            }
            else {
                System.out.println("Chatbot: Sorry, I don't understand that. Can you rephrase?");
            }
        }

        sc.close();
    }
}
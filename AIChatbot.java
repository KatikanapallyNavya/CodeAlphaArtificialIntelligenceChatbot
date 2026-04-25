import java.util.*;

public class AIChatbot {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String userInput;

        System.out.println("=== AI Chatbot ===");
        System.out.println("Type 'exit' to stop chatting.");

        while (true) {
            System.out.print("You: ");
            userInput = sc.nextLine().toLowerCase();

            if (userInput.equals("exit")) {
                System.out.println("Bot: Goodbye!");
                break;
            } 
            else if (userInput.contains("hello") || userInput.contains("hi")) {
                System.out.println("Bot: Hello! How can I help you?");
            } 
            else if (userInput.contains("how are you")) {
                System.out.println("Bot: I am fine. Thank you!");
            } 
            else if (userInput.contains("your name")) {
                System.out.println("Bot: I am a Java AI Chatbot.");
            } 
            else if (userInput.contains("time")) {
                System.out.println("Bot: Please check your system clock.");
            } 
            else if (userInput.contains("bye")) {
                System.out.println("Bot: Bye! Have a nice day.");
                break;
            } 
            else {
                System.out.println("Bot: Sorry, I didn't understand that.");
            }
        }

        sc.close();
    }
}
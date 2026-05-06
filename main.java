import java.util.ArrayList;
import java.util.Scanner;

public class main {

    static boolean loggedIn = true; // assume login already done
    static ArrayList<Message> messages = new ArrayList<>();

    public static void  main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            if (!loggedIn) {
                System.out.println("Please log in first.");
                return;
            }
            
            System.out.println("Welcome to QuickChat.");
            
            System.out.print("How many messages would you like to send? ");
            int maxMessages = input.nextInt();
            input.nextLine();
            
            int choice = 0;
            
            while (choice != 3) {
                System.out.println("\nMenu:");
                System.out.println("1) Send Messages");
                System.out.println("2) Show recently sent messages");
                System.out.println("3) Quit");
                
                System.out.print("Choose option: ");
                choice = input.nextInt();
                input.nextLine();
                
                switch (choice) {
                    
                    case 1 -> {
                        for (int i = 0; i < maxMessages; i++) {
                            
                            System.out.println("\nMessage " + (i + 1));
                            
                            System.out.print("Enter recipient number: ");
                            String recipient = input.nextLine();
                            
                            System.out.print("Enter message: ");
                            String text = input.nextLine();
                            
                            Message msg = new Message(recipient, text, i);
                            
                            if (!msg.checkMessageID()) {
                                System.out.println("Invalid Message ID.");
                                continue;
                            }
                            
                            System.out.println(msg.checkRecipientCell());
                            
                            if (text.length() > 250) {
                                System.out.println("Please enter a message of less than 250 characters.");
                                continue;
                            } else {
                                System.out.println("Message sent");
                            }
                            
                            System.out.println("Message Hash: " + msg.createMessageHash());
                            
                            System.out.println(msg.sentMessage());
                            
                            messages.add(msg);
                        }
                    }
                    
                    case 2 -> System.out.println("Coming Soon.");
                    
                    case 3 -> System.out.println("Goodbye!");
                    
                    default -> System.out.println("Invalid option.");
                }
            }
        }
    }
}
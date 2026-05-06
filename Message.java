import java.util.Random;

public class Message {

    private final String messageID;
    private final int messageNumber;
    private final String recipient;
    private final String message;

    private static int totalMessages = 0;

    public Message(String recipient, String message, int messageNumber) {
        this.recipient = recipient;
        this.message = message;
        this.messageNumber = messageNumber;
        this.messageID = generateMessageID();
        totalMessages++;
    }

    private String generateMessageID() {
        Random rand = new Random();
        long number = (long)(rand.nextDouble() * 1_000_000_0000L);
        return String.format("%010d", number);
    }

    // 1. Check Message ID
    public boolean checkMessageID() {
        return messageID.length() == 10;
    }

    // 2. Check Recipient
    public String checkRecipientCell() {
        if (recipient.length() <= 10 && recipient.startsWith("+")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code.";
        }
    }

    // 3.  Message Hash
    public String createMessageHash() {

        String[] words = message.split(" ");
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();

        String firstTwoID = messageID.substring(0, 2);

        return firstTwoID + ":" + messageNumber + ":" + firstWord + lastWord;
    }

    // 4. Send Message Options
    public String sentMessage() {

        int option = 1; // simulate user choice (can expand)
        return switch (option) {
            case 1 -> "Message successfully sent.";
            case 2 -> "Press 0 to delete the message.";
            case 3 -> "Message successfully stored.";
            default -> "Invalid option.";
        };
    }

    // 5. Print Messages
    public String printMessages() {
        return "Message ID: " + messageID +
               "\nRecipient: " + recipient +
               "\nMessage: " + message;
    }

    // 6. Total Messages
    public static int returnTotalMessages() {
        return totalMessages;
    }

    // 7. Store Message (JSON format simulation)
    public String storeMessage() {
        return "{ \"id\":\"" + messageID + "\", \"recipient\":\"" + recipient + "\", \"message\":\"" + message + "\" }";
    }

    public String getMessageID() {
        return messageID;
    }
}


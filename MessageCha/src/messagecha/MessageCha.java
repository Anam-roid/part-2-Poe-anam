/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package messagecha;

import java.util.Scanner;

/**
 *
 * @author anam
 */
public class MessageCha {

   // METHOD 1 - Creates and returns the unique hash for the message
    public String createMessageHash(String id, int messageNumber, String text) {

        String idNumbers = "";

        for (int i = 0; i < id.length(); i++) {
            if (Character.isDigit(id.charAt(i))) {
                idNumbers += id.charAt(i);
            }

            if (idNumbers.length() == 2) {
                break;
            }
        }

        if (idNumbers.isEmpty()) {
            idNumbers = "00";
        }

        String[] words = text.trim().split(" ");

        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();

        String textPart = firstWord + lastWord;

        return idNumbers + ":" + messageNumber + ":" + textPart;
    }

    // METHOD 2
    public boolean checkMessageID(String id) {

        if (id.length() <= 10) {
            return true;
        } else {
            System.out.println("Message ID is too long. Must be 10 characters or less.");
            return false;
        }
    }

    // METHOD 3
    public String checkRecipientCell(String cell) {

        if (cell.length() <= 10 && (cell.startsWith("0") || cell.startsWith("+"))) {
            return "Cell number is valid.";
        } else {
            return "Invalid cell number. Must start with 0 or + and be 10 characters or less.";
        }
    }

    // METHOD 4
    public String SentMessage(int action) {

        if (action == 1) {
            return "Message successfully sent.";
        }

        if (action == 2) {
            return "Press 0 to delete message.";
        }

        if (action == 3) {
            return "Message successfully stored.";
        }

        return "Invalid choice.";
    }

    // METHOD 5
    public String printMessages() {
        return "Coming Soon.";
    }

    // METHOD 6
    public int returnTotalMessages(int numEntries) {
        return numEntries;
    }

    // METHOD 7
    public String storeMessage(String id, String cell, String text, String hash) {

        String json = "{"
                + "\"id\": \"" + id + "\", "
                + "\"recipient\": \"" + cell + "\", "
                + "\"message\": \"" + text + "\", "
                + "\"hash\": \"" + hash + "\""
                + "}";

        return json;
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        MessageCha msgClass = new MessageCha ();

        int menuChoice = 0;

        System.out.println("Welcome to QuickChat.");

        while (menuChoice != 3) {

            System.out.println("Menu:");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");

            menuChoice = scanner.nextInt();
            scanner.nextLine();

            if (menuChoice == 1) {

                System.out.println("How many messages do you want to enter?");
                int numEntries = scanner.nextInt();
                scanner.nextLine();

                for (int i = 1; i <= numEntries; i++) {

                    System.out.println("Entering details for message " + i);

                    String id;

                    while (true) {

                        System.out.println("Enter Message ID:");
                        id = scanner.nextLine();

                        if (msgClass.checkMessageID(id)) {
                            break;
                        }
                    }

                    String cell;

                    while (true) {

                        System.out.println("Enter Recipient Number:");
                        cell = scanner.nextLine();

                        String check = msgClass.checkRecipientCell(cell);

                        if (check.equals("Cell number is valid.")) {
                            break;
                        }

                        System.out.println(check);
                    }

                    System.out.println("Enter Message Text:");
                    String text = scanner.nextLine();

                    String hash = msgClass.createMessageHash(id, i, text);

                    System.out.println("Message Details");
                    System.out.println("ID: " + id);
                    System.out.println("Hash: " + hash);
                    System.out.println("Recipient: " + cell);
                    System.out.println("Message: " + text);

                    System.out.println("\nCHOOSE: 1.Send  2.Disregard  3.Store");

                    int action = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println(msgClass.SentMessage(action));

                    if (action == 3) {

                        System.out.println("Stored as JSON: "
                                + msgClass.storeMessage(id, cell, text, hash));
                    }
                }

                System.out.println("Total messages sent: "
                        + msgClass.returnTotalMessages(numEntries));

            } else if (menuChoice == 2) {

                System.out.println(msgClass.printMessages());
            }
        }

        System.out.println("Finished.");
        scanner.close();
    }
}
       
    
    

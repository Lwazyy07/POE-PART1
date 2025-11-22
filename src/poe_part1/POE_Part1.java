/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poe_part1;
 import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import java.util.Scanner;

/**
 *
 * @author RC_Student_Lab
 */

public class POE_Part1 {
private static int messageCounter = 1;
    private static final List<Messages> storedMessages = new ArrayList<>();
    private static int maxMessages = 0;
    private static boolean messagesSet = false;
    /**
     * @param args the command line arguments
     * 
     */
    
    public static void main(String[] args) {
      
     Scanner scanner = new Scanner(System.in);
        LoginDetails obj = new LoginDetails();
       
        String recipient = null;
        String username = "";
        String password = "";
        String cellphone = "";
        boolean exit = false;
        boolean login = false;
       
        System.out.println("Hi there welcome to my App");
        System.out.println("=============================");
          
        while (!exit && !login) {
            System.out.println("=============================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Please select an option: "); 
         
            // Validate menu option input
            int option = 0;
            try {
                option = scanner.nextInt();
                scanner.nextLine(); // Consume newline
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear invalid input
                continue;
            }
            
            switch(option) {
                case 1:
                    // Registration code
                    do {
                        System.out.println("Hey, Please enter a username less than 5 characters and contains a '_' underscore");
                        username = scanner.nextLine();
                        obj.username = username;
                        if(obj.ValidUsername(username)) {
                            System.out.println("Username successfully captured.");
                        } else {
                            System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters");
                        }
                    } while(!obj.ValidUsername(username));
        
                    do {
                        System.out.println("Please enter your password (min 8 characters, must contain: capital letter, number, special character):");
                        password = scanner.nextLine();
                        obj.password = password;
                        obj.username = username;

                        if (obj.ValidPassword(password)) {
                            System.out.println("Password successfully added.");
                        } else {
                            System.out.println("Password does not meet complexity requirements.");
                        }
                    } while (!obj.ValidPassword(password));      
        
                    do {
                        System.out.println("Please enter your SA (+27) number (12 characters total):");
                        cellphone = scanner.nextLine();
                        obj.cellphone = cellphone;

                        if (obj.ValidCellnumber(cellphone)) {
                            System.out.println("Cellphone number successfully added.");
                        } else {
                            System.out.println("Cellphone number incorrectly formatted or does not contain international code.");
                        }
                    } while (!obj.ValidCellnumber(cellphone));
                    break;
               
                case 2:          
                    // Login process
                    System.out.println("\n--- Login ---");
                    
                    if (username == null || username.isEmpty()) {
                        System.out.println("No account registered yet. Please register first.");
                        break;
                    }
                    
                    System.out.println("Please enter your username:");
                    String enteredUsername = scanner.nextLine();
                    
                    System.out.println("Please enter your password:");
                    String enteredPassword = scanner.nextLine();
                    
                    if (obj.Login(enteredUsername, enteredPassword)) {
                        System.out.println("Login successful! Welcome, " + username);
                        // Set number of messages
                        if (!messagesSet) {
                            System.out.print("How many messages do you wish to send? ");
                            try {
                                maxMessages = scanner.nextInt();
                                scanner.nextLine(); // Consume newline
                                messagesSet = true;
                            } catch (Exception e) {
                                System.out.println("Invalid input. Setting default to 5 messages.");
                                maxMessages = 5;
                                messagesSet = true;
                            }
                        }
                        showMessagingMenu(scanner, username);
                        login = true;
                    } else {
                        System.out.println("Login failed. Invalid username or password.");
                    }
                    break;
                    
                case 3:
                    System.out.println("Goodbye..");
                    exit = true;
                    break;
                    
                default:
                    System.out.println("You have selected an invalid option");
            }
        }
        scanner.close();      
    }

    private static void showMessagingMenu(Scanner scanner, String username) {
        boolean quitMessaging = false;
        int messagesSent = 0;
        
        System.out.println("\n====================================");
        System.out.println("Welcome to QuickChat");
        System.out.println("====================================");
        System.out.println("You can send up to " + maxMessages + " messages");

        while (!quitMessaging && messagesSent < maxMessages) {
            System.out.println("\n--- QuickChat Menu ---");
            System.out.println("Messages sent: " + messagesSent + "/" + maxMessages);
            System.out.println("1. Send Message");
            System.out.println("2. Send Stored Messages");
            System.out.println("3. Message Operations");
            System.out.println("4. Quit");
            System.out.print("Please select an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1-4.");
                scanner.nextLine(); // clear invalid input
                continue;
            }

            int messagingOption = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (messagingOption) {
                case 1:
                    if (messagesSent >= maxMessages) {
                        System.out.println("You have reached your message limit of " + maxMessages + " messages.");
                        break;
                    }
                    if (sendMessage(scanner, messagesSent + 1)) {
                        messagesSent++;
                    }
                    break;
                    
                case 2:
                    sendStoredMessages();
                    break;
                    
                case 3:
                    MessageOperation();
                    break;
                    
                case 4:
                    System.out.println("Thank you for using QuickChat. Goodbye, " + username + "!!");
                    quitMessaging = true;
                    break;
                    
                default:
                    System.out.println("Invalid option. Please select 1, 2, 3, or 4.");
            }
        }
        
        if (messagesSent >= maxMessages) {
            System.out.println("\nYou have reached your message limit of " + maxMessages + " messages.");
            System.out.println("Thank you for using QuickChat!");
        }
    }
    
    private static boolean sendMessage(Scanner scanner, int messageNumber) {
        String messageID = Messages.generateMessageID();
        System.out.println("Message ID: " + messageID);
         
        // Get recipient
        String recipient;
        do {
            System.out.print("Enter recipient's cellphone number (with international code, max 10 digits after +27): ");
            recipient = scanner.nextLine();
            if (!Messages.isValidRecipient(recipient)) {
                System.out.println("Invalid recipient number. Please ensure it has the correct international code and format.");
            }
        } while (!Messages.isValidRecipient(recipient));
       
        // Get message
        String message;
        while (true) {
            System.out.print("Enter your message (max 250 characters): "); 
            message = scanner.nextLine();
            
            if (message.length() <= 250 && !message.trim().isEmpty()) {
                System.out.println("Message content accepted.");
                break;
            } else if (message.length() > 250) { 
                System.out.println("Message too long! Maximum 250 characters allowed.");
            } else {
                System.out.println("Message cannot be empty.");
            }
        }
        
        // Generate message hash
        Messages newMessage = new Messages(messageID, messageNumber, recipient, message, "");
        String messageHash = newMessage.GenerateMessageHash();
        System.out.println("Generated Message Hash: " + messageHash);
        
        // Ask for action
        System.out.println("\nChoose an action for this message:");
        System.out.println("1. Send message");
        System.out.println("2. Disregard message");
        System.out.println("3. Store message to send later");
        System.out.print("Select option: ");
        
        int action = 0;
        try {
            String input = scanner.nextLine().trim();
            action = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Message stored by default.");
            action = 3;
        }

        // Process the action
        switch (action) {
            case 1:
                try {
                    String sentDetails = formatMessageDetailsForDialog(newMessage);
                    JOptionPane.showMessageDialog(null, sentDetails, "Message Sent Successfully", JOptionPane.INFORMATION_MESSAGE);
                    System.out.println("Message sent successfully!");
                    return true;
                } catch (Exception e) {
                    System.out.println("Error displaying dialog. Message sent to: " + recipient);
                    System.out.println("Message: " + message);
                    return true;
                }
                
            case 2:
                System.out.println("Message disregarded.");
                return false;
                
            case 3:
                storedMessages.add(newMessage);
                System.out.println("Message stored for later sending.");
                return false;
                
            default:
                System.out.println("Invalid option. Message stored by default.");
                storedMessages.add(newMessage);
                return false;
        }
    }
        
    private static void sendStoredMessages() {
        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages to send.");
            return;
        }
        
        System.out.println("Sending " + storedMessages.size() + " stored messages:");
        
        for (Messages message : storedMessages) {
            displayMessageDetails(message);
        }
        storedMessages.clear();
        System.out.println("All stored messages have been sent.");
    }
    
    public static void displayMessageDetails(Messages message) {
        String details = "MESSAGE SENT SUCCESSFULLY!\n\n" +
                "Message ID: " + message.getMessageID() + "\n" +
                "Message Hash: " + message.getMessageHash() + "\n" +
                "Recipient: " + message.getRecipient() + "\n" +
                "Message: " + message.getMessage() + "\n" +
                "Message Number: " + message.getMessageNumber() + "\n\n" +
                "Timestamp: " + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        
        System.out.println(details);
        JOptionPane.showMessageDialog(null, details, "Message Sent", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static String formatMessageDetailsForDialog(Messages message) {
        return "MESSAGE SENT SUCCESSFULLY!\n\n" +
               "Message ID: " + message.getMessageID() + "\n" +
               "Message Hash: " + message.getMessageHash() + "\n" +
               "Recipient: " + message.getRecipient() + "\n" +
               "Message: " + message.getMessage() + "\n" +
               "Message Number: " + message.getMessageNumber() + "\n\n" +
               "Timestamp: " + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public static void MessageOperation() {
        try {
            // Get the number of messages from user
            String messageCountInput = JOptionPane.showInputDialog("Enter the number of messages:");
            if (messageCountInput == null) {
                return; // User clicked cancel
            }
            
            int messageCount = Integer.parseInt(messageCountInput);
            
            // Validate input
            if (messageCount <= 0) {
                JOptionPane.showMessageDialog(null, "Please enter a positive number of messages.");
                return;
            }

            // Create an instance of Arrays_Methods class
            Arrays_Methods messangerOperator = new Arrays_Methods(messageCount);

            // Loop through each message position to collect data
            for (int i = 0; i < messageCount; i++) {
                // Get message content from user
                String messageContent = JOptionPane.showInputDialog("Enter message " + (i + 1) + ":");
                if (messageContent == null) continue;
                
                // Get sender information
                String sender = JOptionPane.showInputDialog("Enter sender for message " + (i + 1) + ":");
                if (sender == null) continue;
                
                // Get recipient information  
                String recipient = JOptionPane.showInputDialog("Enter recipient for message " + (i + 1) + ":");
                if (recipient == null) continue;
                
                // Store the complete message with sender and recipient info
                String fullMessage = "From: " + sender + " | To: " + recipient + " | Message: " + messageContent;
                
                // Store recipient in the recipients array
                messangerOperator.recipients[i] = recipient;
                
                // Call sentMessage method to store the message
                messangerOperator.sentMessage(fullMessage, i + 1);
                
                // Generate and store message hash
                String messageHash = Integer.toString(fullMessage.hashCode());
                messangerOperator.savedHashMessage(messageHash, i + 1);
                
                // Generate and store message ID
                String messageID = "MSG_" + (i + 1) + "_" + System.currentTimeMillis();
                messangerOperator.MessageID(messageID, i + 1);
            }

            // Only proceed if we have messages
            if (messageCount > 0) {
                // Display senders and recipients
                displaySendersAndRecipients(messangerOperator);

                // Display complete report of all messages
                messangerOperator.DisplayReport();

                // Find and display the longest message
                messangerOperator.getLongestMessage();

                // Search for a specific message by ID
                String searchID = JOptionPane.showInputDialog("Enter Message ID to search:");
                if (searchID != null) {
                    String foundMessage = messangerOperator.getMessageDetailsUsingID(searchID);
                    JOptionPane.showMessageDialog(null, "Message found: " + foundMessage);
                }

                // Search for messages sent to a particular recipient
                String searchRecipient = JOptionPane.showInputDialog("Enter recipient name to search:");
                if (searchRecipient != null) {
                    searchMessagesByRecipient(messangerOperator, searchRecipient);
                }

                // Option to disregard a message by hash
                String hashToRemove = JOptionPane.showInputDialog("Enter message hash to disregard:");
                if (hashToRemove != null) {
                    messangerOperator.DisregardingMessageHAsh(hashToRemove);
                }
            } else {
                JOptionPane.showMessageDialog(null, "No messages were entered.");
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid number entered. Please enter a valid integer.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "An error occurred: " + e.getMessage());
        }
    }
    
    // Add these missing methods that are called from MessageOperation
    private static void displaySendersAndRecipients(Arrays_Methods manager) {
        // Implementation for displaying senders and recipients
        StringBuilder report = new StringBuilder("SENDER AND RECIPIENT REPORT:\n\n");
        
        for (int i = 0; i < manager.count; i++) {
            if (manager.sent_message[i] != null && !manager.sent_message[i].isEmpty()) {
                String message = manager.sent_message[i];
                int fromIndex = message.indexOf("From: ");
                int toIndex = message.indexOf(" | To: ");
                int messageIndex = message.indexOf(" | Message: ");
                
                if (fromIndex != -1 && toIndex != -1 && messageIndex != -1) {
                    String sender = message.substring(fromIndex + 6, toIndex);
                    String recipient = message.substring(toIndex + 7, messageIndex);
                    
                    report.append("Message ").append(i + 1).append(":\n")
                          .append("  Sender: ").append(sender).append("\n")
                          .append("  Recipient: ").append(recipient).append("\n\n");
                }
            }
        }
        
        JOptionPane.showMessageDialog(null, report.toString());
    }
    
    private static void searchMessagesByRecipient(Arrays_Methods manager, String recipient) {
        // Implementation for searching messages by recipient
        StringBuilder results = new StringBuilder("MESSAGES SENT TO: " + recipient + "\n\n");
        int foundCount = 0;
        
        for (int i = 0; i < manager.count; i++) {
            if (manager.sent_message[i] != null && !manager.sent_message[i].isEmpty()) {
                String message = manager.sent_message[i];
                int toIndex = message.indexOf(" | To: ");
                int messageIndex = message.indexOf(" | Message: ");
                
                if (toIndex != -1 && messageIndex != -1) {
                    String messageRecipient = message.substring(toIndex + 7, messageIndex);
                    
                    if (messageRecipient.equalsIgnoreCase(recipient)) {
                        String messageContent = message.substring(messageIndex + 12);
                        int fromIndex = message.indexOf("From: ");
                        String sender = message.substring(fromIndex + 6, toIndex);
                        
                        results.append("Message ").append(i + 1).append(":\n")
                              .append("  From: ").append(sender).append("\n")
                              .append("  Message: ").append(messageContent).append("\n\n");
                        foundCount++;
                    }
                }
            }
        }
        
        if (foundCount == 0) {
            results.append("No messages found for recipient: ").append(recipient);
        } else {
            results.append("Total messages found: ").append(foundCount);
        }
        
        JOptionPane.showMessageDialog(null, results.toString());
    }
}
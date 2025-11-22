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
      
        // TODO code application logic here
       





    
   
       
    
       
       Scanner scanner =new Scanner(System.in);
       LoginDetails obj = new LoginDetails ();
       
       String recipient = null;
     
       Messages.isValidRecipient(recipient);
       String username="";
       String password = "";
       String cellphone="";
       boolean exit = false;
       boolean login = false;
       Messages.generateMessageID();
       
       obj.Reg(username, password,cellphone);
       
       
   
       System.out.println("Hi there welcome to my App");
        System.out.println("=============================");
          
        
        
       while (!exit&& !login) {
            System.out.println("=============================");

       System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
         System.out.print("Please select an option: "); 
         
          // Validate menu option input
            int option = scanner.nextInt();
            
        //for 3 switch options
        switch(option){
            case 1 :
                //Registration code
                 do{
            System.out.println("Hey ,Please enter a username" +" less than 5 characters and contains a '_' underscore");
             username =scanner.next();
              obj.username=username;
             if(obj.ValidUsername(username)){
                 System.out.println("Username succesfully captured.");
             }else{
                 System.out.println("Username is not correctly formatted,please ensure that"+
                         "your username contains an uderscore and is no more than five characters");
             }
             
        }while(!obj.ValidUsername(username));// run loop until username is good
        
         do {
    System.out.println("Please enter your password (min 8 characters, must contain: capital letter, number, special character):");
    password = scanner.next();
    obj.password = password;
    obj.username= username;

    if (obj.ValidPassword(password)) {
        System.out.println("Password successfully added.");
    } else {
        System.out.println("Password does not meet complexity requirements.");
    }
   }while (!obj.ValidPassword(password));      
        
        
        do {
            System.out.println("Please enter your SA (+27) number (12 characters total):");
            cellphone = scanner.next();
            obj.cellphone = cellphone; // store cellphone input

            if (obj.ValidCellnumber(cellphone)) {
                System.out.println("Cellphone number succesfully added.");
            } else {
                System.out.println("Cellphone number incorrectly formatted or does not contain international"
                        + "code.");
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
                    String enteredUsername = scanner.next();
                    
                    System.out.println("Please enter your password:");
                    String enteredPassword = scanner.next();
                    
                    if (obj.Login(enteredUsername, enteredPassword)) {
                        System.out.println(" Login successful! Welcome,"+ username  );
                        // Set number of messages
                        if (!messagesSet) {
                            System.out.print("How many messages do you wish to send? ");
                            maxMessages = scanner.nextInt();
                            scanner.nextLine(); // Consume newline
                            messagesSet = true;
                        }
                         showMessagingMenu( scanner, username);
                } else {
                    
                        System.out.println(" Login failed. Invalid username or password.");
                    }
                    login=true;
                    break;
                    
                //code for login
            case 3:
                System.out.println( "Goodbye..");
                exit=true;
                // code for exit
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

        while (!quitMessaging&& messagesSent < maxMessages) {
            System.out.println("\n--- QuickChat Menu ---");
            System.out.println("Messages sent: " + messagesSent + "/" + maxMessages);
            System.out.println("1. Send Message");
            System.out.println("2. Send Stored Messages");
            System.out.println("3. Coming Soon");
            System.out.println("4. Quit");
            System.out.print("Please select an option: ");

          // Add input validation
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number between 1-4.");
            scanner.nextLine(); // clear invalid input
            continue;
        }

        int messagingOption = scanner.nextInt();
        scanner.nextLine();//consume newline

            switch (messagingOption) {
                case 1:
                    if (messagesSent >= maxMessages) {
                        System.out.println("You have reached your message limit of " + maxMessages + " messages.");
                        break;
                    }
                    sendMessage(scanner, messagesSent +1);  
                    messagesSent++;
                    break;
                    
                case 2:
                    sendStoredMessages();
                    break;
                    
                case 3:
                    System.out.println("This feature is coming soon! Stay tuned for updates.");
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
    
    
    private static void sendMessage(Scanner scanner, int messageNumber) {
        
         String messageID = Messages.generateMessageID();
      // Now messageID variable contains the random number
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
        
        do {
            System.out.print("Enter your message (max 250 characters): "); 
            message = scanner.nextLine();
            if (message.length() < 250 ) {
                System.out.println("Message Sent");
              break;// exit loop whne answer valid  
            }else{ 
                System.out.println("Message too long! Maximum 250 characters allowed.");
            }
           
            
        } while (message.length() < 250);
        
         // Generate message hash
       // Create Messages object and generate hash
Messages newMessage = new Messages(messageID, messageNumber, recipient,message ,"");
String messageHash = newMessage.GenerateMessageHash(); // Call the instance method

System.out.println("Generated Message Hash: " + messageHash);
        
        // Ask for action
        System.out.println("\nChoose an action for this message:");
        System.out.println("1. Send message");
        System.out.println("2. Disregard message");
        System.out.println("3. Store message to send later");
        System.out.print("Select option: ");
        
     String Disregarded_Messages="";
     
       int action =0;
try {
    action = Integer.parseInt(scanner.nextLine());
} catch (NumberFormatException e) {
    System.out.println("Invalid input. Message stored by default.");
    action = 3; // Default to store message
}

        
        switch (action) {
            case 1:
                
             String sentDetails = formatMessageDetailsForDialog(newMessage);
        JOptionPane.showMessageDialog(null, sentDetails, "Message Sent Successfully", JOptionPane.INFORMATION_MESSAGE);
        System.out.println("Message sent successfully!");
        break;
                

       
            case 2:
                // Disregard message
                System.out.println("Message disregarded.");
                messageCounter--; // Decrement counter since we're not using this message
                break;
            case 3:
                // Store message
                storedMessages.add(newMessage );
                System.out.println("Message stored for later sending.");
                messageCounter--; // Decrement counter since we're storing it
                break;
            default:
                System.out.println("Invalid option. Message stored by default.");
                storedMessages.add(newMessage);
                messageCounter--;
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
    
    System.out.println(details); // Print to console
    JOptionPane.showMessageDialog(null, details, "Message Sent", JOptionPane.INFORMATION_MESSAGE); // Show in dialog
}
       // Format message details for JOptionPane display
private static String formatMessageDetailsForDialog(Messages message) {
    return "MESSAGE SENT SUCCESSFULLY!\n\n" +
           "Message ID: " + message.getMessageID() + "\n" +
           "Message Hash: " + message.getMessageHash() + "\n" +
           "Recipient: " + message.getRecipient() + "\n" +
           "Message: " + message.getMessage() + "\n" +
           "Message Number: " + message.getMessageNumber() + "\n\n" +
           "Timestamp: " + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
}

// Get the number of messages from user
        int messageCount = Integer.parseInt(JOptionPane.showInputDialog("Enter the number of messages:"));
        
        // Create an instance of Arrays_Methods class
        Arrays_Methods messangerOperator = new Arrays_Methods(messageCount);
        
        // Loop through each message position to collect data
        for (int i = 0; i < messageCount; i++) {
            // Get message content from user
            String message = JOptionPane.showInputDialog("Enter message " + (i + 1) + ":");
            
            // Get sender information
            String sender = JOptionPane.showInputDialog("Enter sender for message " + (i + 1) + ":");
            
            // Get recipient information  
            String recipient = JOptionPane.showInputDialog("Enter recipient for message " + (i + 1) + ":");
            
            // Store the complete message with sender and recipient info
            String fullMessage = "From: " + sender + " | To: " + recipient + " | Message: " + message;
            
            // Call sentMessage method to store the message
            messangerOperator.sentMessage(fullMessage, i + 1);
            
            // Generate and store message hash (simple example)
            String messageHash = Integer.toString(fullMessage.hashCode());
            messangerOperator.savedHashMessage(messageHash, i + 1);
            
            // Generate and store message ID
            String messageID = "MSG_" + (i + 1) + "_" + System.currentTimeMillis();
            messangerOperator.MessageID(messageID, i + 1);
            
            // Increment the message counter
           messangerOperator.count++;
        }
         messangerOperator.displaySendersAndRecipients (Arrays_Methods manager);
        // Display complete report of all messages
         messangerOperator.DisplayReport();
        
        // Find and display the longest message
         messangerOperator.getLongestMessage();
        
         
        // Search for a specific message by ID
        String searchID = JOptionPane.showInputDialog("Enter Message ID to search:");
        String foundMessage =  messangerOperator.getMessageDetailsUsingID(searchID);
        JOptionPane.showMessageDialog(null, "Message found: " + foundMessage);
        
        // Display sender and recipient of all sent messages
        displaySendersAndRecipients(Arrays_Methods manager);
        
        // Search for messages sent to a particular recipient
        String searchRecipient = JOptionPane.showInputDialog("Enter recipient name to search:");
        searchMessagesByRecipient(Arrays_Methods manager, searchRecipient);
        
        // Option to disregard a message by hash
        String hashToRemove = JOptionPane.showInputDialog("Enter message hash to disregard:");
         messangerOperator.DisregardingMessageHAsh(hashToRemove);

    
    
} 
   





    
    
    
    


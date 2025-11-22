/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poe_part1;
import javax.swing.JOptionPane;
/**
 *
 * @author RC_Student_Lab
 */
public class Arrays_Methods {
 

   int count=0;
     String [] sent_message;
    String[] Disregarded_Messages;
    String [] stored_messages;
    String [] message_Hash;
    String[] Message_ID;
    String [] recipients ;
    
    public void initialiseArrays(){
        for (int i = 0 ; i < count; i++){
        this.sent_message [i] =""; 
        this.Disregarded_Messages[i]="";
        this.Message_ID [i]="";
        this.stored_messages [i]="";
        this.message_Hash[i]="";
        this.recipients [i]="";
        }
    }
        // Constructor for array-based initialization
   public Arrays_Methods(int messageCount) {
    // Create arrays with the specified size
    this.sent_message = new String[messageCount];
    this.Disregarded_Messages = new String[messageCount];
    this.Message_ID = new String[messageCount];
    this.stored_messages = new String[messageCount];
    this.message_Hash = new String[messageCount];
    this.recipients = new String[messageCount];
    
    // Initialize count to 0 - we'll increment as we add messages
    this.count = 0;
    
    initialiseArrays();
}
     public String [] getSentMessage(){
         return this.sent_message;
     }
     public String [] getMessageHashh(){
         return this.message_Hash;
     }

    public String [] getMessagesID(){
        return this.sent_message; 
     }
    public String [] getStoredMessage(){
        return this.stored_messages; 
     }
    //Display that longest message
    public void getLongestMessage() {
    // Check if there are any messages to process
    if (this.count == 0 || this.sent_message == null) {
        JOptionPane.showMessageDialog(null, "No messages available");
        return;
    }
    
    // Initialize max with the length of the first message
    int max = this.sent_message[0].length();
    int position = 0;
    
    // Loop through all messages in the sent_message array
    for (int i = 0; i < this.count; i++) {
        // Check if current message is longer than current max
        if (this.sent_message[i].length() > max) {
            // Update max to the new longest length
            max = this.sent_message[i].length();
            // Update position to remember where the longest message is
            position = i;
        }
    }
    
    // Display the longest message found
    JOptionPane.showMessageDialog(null, "Longest Message: " + this.sent_message[position]);
}
  
    public String getMessageInfoAtIndex(int index){
        return "Sent Messages:"+this.sent_message[index] +"\n"
           +"Message Hash:"+this.message_Hash[index] +"\n"   
                +"Message ID" +this.Message_ID[index];
    }//getters

    public void MessageID( String Message_ID,int message_Numbers){
       this.Message_ID[message_Numbers -1] = Message_ID;  
     }
     public void savedHashMessage( String message_Hash,int message_Numbers){
        this.message_Hash[message_Numbers -1] = message_Hash;
    }
     
     public void sentMessage(String sentMessage, int message_Numbers){
        this.sent_message[message_Numbers -1] =sentMessage;
        //behind the scences
        this.stored_messages[message_Numbers-1]=sentMessage;
        
    }
    //Search for message ID and display the corresponding recipient and message
   public String getMessageDetailsUsingID(String ID) {
    // Store the found message details
    String foundRecipient = "";
    String foundMessage = "";
    
    // Loop through all Message_IDs to find matching ID
    for(int i = 0; i < this.count; i++) {
        // Check if current Message_ID at position i matches the search ID
        if (this.Message_ID[i].equals(ID)) {
            // If match found, retrieve the corresponding recipient and message
           
            foundRecipient = this.recipients[i]; 
            foundMessage = this.stored_messages[i];
            // Return formatted string with both recipient and message
            return "Recipient: " + foundRecipient + ", Message: " + foundMessage;
        }
    }
    // Return this if no matching ID was found after checking all positions
    return "Message not found";
}
   //display& report
   public void DisplayReport(){
   String message = "";
   for (int a= 0; a <this.count;a++){
       if(!this.sent_message[a].equals("")){
       message+= ("Sent Message :"+ this.sent_message[a]+
               "\n Message Hash"+this.message_Hash[a]+
               "\nMessage ID:"+this.Message_ID[a]+"\n");
   }
   } 
   JOptionPane.showMessageDialog(null, message); 
}
    
   //Disregard message using messageHash
     public void  DisregardingMessageHAsh(String Hash){
       //loop through the messageID Array
       boolean disregarded =false; 
        for(int i=0; i< this.count;i++){
            if (this.message_Hash[i].equals(Hash)){
             //store the sent message using the hash to find it
             this.Disregarded_Messages[i]=
                     this.sent_message[i];
             //remove the message from
                this.Message_ID[i]="";
               this.sent_message[i]="";
               this.message_Hash[i]="";
               disregarded = true;
               JOptionPane.showMessageDialog(null,"Message Successfully disregarded");
               this.DisplayReport();
               break;
             
            }
        }
        if(disregarded == false){
            JOptionPane.showMessageDialog(null,"Message Not Disregarded");
        } 
            }
     public void DisplayDisregardedMessage(){
         String message ="";
         for(int a = 0 ;a<this.count;a++){
             if(!this.Disregarded_Messages[a].equals("")){
                 message  = "Disregarded message:" + this.Disregarded_Messages[a];
             }
             JOptionPane.showMessageDialog(null,message);
         
     }
     }
     
   public static void displaySendersAndRecipients(Arrays_Methods manager) {
        // Get all sent messages array
        String[] sentMessages = manager.getSentMessage();
        
        // Create a string to build the display content
        StringBuilder report = new StringBuilder("SENDER AND RECIPIENT REPORT:\n\n");
        
        // Loop through all sent messages
        for (int i = 0; i < manager.count; i++) {
            // Check if the message slot is not empty
            if (sentMessages[i] != null && !sentMessages[i].isEmpty()) {
                // Extract sender and recipient from the message format
                String message = sentMessages[i];
                
                // Find the positions of sender and recipient in the string
                int fromIndex = message.indexOf("From: ");
                int toIndex = message.indexOf(" | To: ");
                int messageIndex = message.indexOf(" | Message: ");
                
                // Extract sender name (between "From: " and " | To: ")
                String sender = message.substring(fromIndex + 6, toIndex);
                
                // Extract recipient name (between " | To: " and " | Message: ")
                String recipient = message.substring(toIndex + 7, messageIndex);
                
                // Add to the report
                report.append("Message ").append(i + 1).append(":\n")
                      .append("  Sender: ").append(sender).append("\n")
                      .append("  Recipient: ").append(recipient).append("\n\n");
            }
        }
        
        // Display the complete report
        JOptionPane.showMessageDialog(null, report.toString());
    }
     // Method to search for messages sent to a particular recipient
    public static void searchMessagesByRecipient(Arrays_Methods manager, String recipient) {
        // Get all sent messages array
        String[] sentMessages = manager.getSentMessage();
        
        // Create a string to build search results
        StringBuilder results = new StringBuilder("MESSAGES SENT TO: " + recipient + "\n\n");
        
        // Counter for found messages
        int foundCount = 0;
        
        // Loop through all sent messages
        for (int i = 0; i < manager.count; i++) {
            // Check if message exists
            if (sentMessages[i] != null && !sentMessages[i].isEmpty()) {
                String message = sentMessages[i];
                
                // Extract recipient from current message
                int toIndex = message.indexOf(" | To: ");
                int messageIndex = message.indexOf(" | Message: ");
                String messageRecipient = message.substring(toIndex + 7, messageIndex);
                
                // Check if this message is for the searched recipient
                if (messageRecipient.equalsIgnoreCase(recipient)) {
                    // Extract the actual message content
                    String messageContent = message.substring(messageIndex + 12);
                    
                    // Extract sender
                    int fromIndex = message.indexOf("From: ");
                    String sender = message.substring(fromIndex + 6, toIndex);
                    
                    // Add to results
                    results.append("Message ").append(i + 1).append(":\n")
                          .append("  From: ").append(sender).append("\n")
                          .append("  Message: ").append(messageContent).append("\n\n");
                    foundCount++;
                }
            }
        }
        
        // Check if any messages were found
        if (foundCount == 0) {
            results.append("No messages found for recipient: ").append(recipient);
        } else {
            results.append("Total messages found: ").append(foundCount);
        }
        
        // Display search results
        JOptionPane.showMessageDialog(null, results.toString());
    }
        }

   


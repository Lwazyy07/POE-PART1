/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poe_part1;
  import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JOptionPane;

/**
 *
 * @author RC_Student_Lab
 */
public class Messages {
   

    
     public String messageID ="";
    public int messageNumber =0;
    public String recipient="";
    public String message ="";
    public String messageHash="";
    
    
    
     //constructor
    public Messages(String messageID, int messageNumber, String recipient, String message, String messageHash) {
        this.messageID = messageID;
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.message = message ;
        this.messageHash = messageHash;
    }
    
    
    // Getters
    public String getMessageID() {
        return messageID;
    }
    
    public int getMessageNumber() {
        return messageNumber;
    }
    
    public String getRecipient() {
        return recipient;
    }
    
    public String getMessage() {
        return  message;
    }
    
    public String getMessageHash() {
        return messageHash;
         
    }
     
   
 
    
     
     public static String generateMessageID() {
    Random random = new Random();
    long randomNumber = 1000000000L + (long)(random.nextDouble() * 9000000000L);
    return String.valueOf(randomNumber);
}
    
        

    
    public static boolean isValidRecipient(String recipient) {
        // Check if recipient starts with +27 and has exactly 12 characters total
        if (recipient == null || recipient.length() != 12 || !recipient.startsWith("+27")) {
            return false;
        }
        
        // Check if the remaining characters are digits
        String numberPart = recipient.substring(3);
        return numberPart.matches("\\d{9}"); // 9 digits after +27
    }
    
    public  String  GenerateMessageHash(){
        //temp variables
        
        String twoDigits =messageID.substring(0,2);
        String numberOfMessages =Integer.toString(messageNumber);
        String firstWord ="";
         String lastWord ="";
          //split message
          // split sentence into words based on spaces
          String[] words= this.message.split("\\s+");
          // check for any other words
          
          if(words.length > 0){
              //first word
              firstWord =words[0].toUpperCase();
              //last word
              lastWord= words[words.length -1].toUpperCase();
              System.out.println("First word:"+firstWord);
              System.out.println("Last word:"+lastWord);
              
          }else{
              System.out.println("The sentence is empty.");
          }
          this.messageHash =twoDigits + ":"+ numberOfMessages +":"+firstWord+lastWord;
          return twoDigits + ":"+ numberOfMessages +":"+firstWord+lastWord;
    }
    
     
     
        }
     

    

 


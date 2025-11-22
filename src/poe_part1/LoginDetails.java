/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poe_part1;

/**
 *
 * @author RC_Student_Lab
 */
public class LoginDetails {
   

   
    
   String username ="";
    String password = "";
    String cellphone =" ";
   
    
    
    public boolean ValidUsername(String username){
      return(username.length() <=5 && username.contains("_")) ;
    }
     
    public boolean ValidCellnumber( String cellphone) {
    return cellphone != null && 
           cellphone.matches("^\\+27\\d{9}$");
}
     
    public boolean ValidPassword(String password) {
    if (password == null && password.length() <= 8) {
        return false;
    }
    
    boolean hasUpperCase = false;
    boolean hasDigit = false;
    boolean hasSpecialChar = false;
    
    for (char c : password.toCharArray()) {
        if (Character.isUpperCase(c)) {
            hasUpperCase = true;
        } else if (Character.isDigit(c)) {
            hasDigit = true;
        } else if (!Character.isLetterOrDigit(c)) {
            hasSpecialChar = true;
        
            
        }
        
        // Early exit if all conditions are met
        if (hasUpperCase && hasDigit && hasSpecialChar) {
            break;
        }
    }
    
    return hasUpperCase && hasDigit && hasSpecialChar;
    
}
     public String Reg (String username, String password,String cellphone){
       
        this.username = username;
        this.password = password ;
        this.cellphone= cellphone;
        
        
     return username+password;
        //end of method
    }
     public boolean Login(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername)&&
               this.password.equals(enteredPassword);// will return
     }
    }//end of login
    



    
        
        
        
        
       


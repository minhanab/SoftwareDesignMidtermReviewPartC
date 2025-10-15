/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermreviewcodeforpartc;

/**
 *
 * @author USER
 */
public class PasswordValidator {
    
    public boolean validate(String password) {
        if(password == null) {
            return false;
        }
    
       
        if(password.length() < 8) {
             
            return false;
        }
        
        if(!password.matches(".*[^A-Za-z0-9].*")){
            
            return false;
        }
        
        return true;
    }
    
}


    
 
   
/**
 * @author Zubear Nassimi
 */
package passwordvalidator;

import static java.lang.Character.UPPERCASE_LETTER;
import java.util.*;

public class PasswordValidator 
{
    public static void main(String[] args) 
    {
        String valid = "badInput";
        do
        {    
            //String password input from user
            Scanner input = new Scanner(System.in);
            System.out.println("enter the password:");
            String password = input.next();
            
            if(checkLength(password))
            {
                
                if(checkUpperCase(password))
                {
                
                    if(checkSpecialChar(password))
                    {
                        valid = "Password created!";
                    }
                    else
                    {
                        System.out.println("Password is not valid, one Special character required");
                    }
                }
                else
                {
                    System.out.println("Passowrd is not valid, one Uppercase letter required");
                }
            }
            else
            {
                System.out.println("Password is not valid, minimum 8 characters required");
            }
        }
        while(valid.equals("badInput"));
        
        System.out.print(valid);
    }
    
    //unit testing tests methods only
    public static boolean checkLength(String pass) //static method you can call using the method name, no need to call an object.
    {
        if(pass.length() >= 8)
        {
            return true;
        }
        return false;
    }
    
    public static boolean checkUpperCase(String pass)
    {   
        boolean result = false;
        
        //creating array
        char userPass[] = new char[pass.length()];
        
        //loading array
        for (int i = 0 ; i < userPass.length ; i++)
        {
            userPass[i] = pass.charAt(i);
            
            if(Character.getType(userPass[i]) == UPPERCASE_LETTER)
            {
                result = true;
                break;
            }
        }
        return result;
    }
    
    public static boolean checkSpecialChar(String pass)
    {
        boolean result = false;
        
        //creating arrays
        char specialChar[] = new char[10];
        char userPass[]    = new char[pass.length()];
        
        //loading array for special characters 
        specialChar[0]= "/".charAt(0);
        specialChar[1]= "*".charAt(0);
        specialChar[2]= "-".charAt(0);
        specialChar[3]= "+".charAt(0);
        specialChar[4]= "_".charAt(0);
        specialChar[5]= "@".charAt(0);
        specialChar[6]= "&".charAt(0);
        specialChar[7]= "$".charAt(0);
        specialChar[8]= "#".charAt(0);
        specialChar[9]= "%".charAt(0);
        
        //loading array for user password
        for (int i = 0 ; i < userPass.length ; i++)
        {   
            userPass[i] = pass.charAt(i);
        }
        
        //sorting arrays before searching
        Arrays.sort(userPass);
        Arrays.sort(specialChar);
        
        //searching password for special characters
        for (int i = 0 ; i < specialChar.length ; i++)
        {
            
            int j = Arrays.binarySearch(userPass, specialChar[i]);
           
            //if there is a match, binary search will return index number
            //if there is no match, binary search will return negative number (-(index)-1)
            if(j >= 0)
            {
                result = true;
                break;
            } 
        }    
        return result;
    }
}

//continue 101.58min
import java.util.Scanner;
public class palindrome{
    public static boolean isPalindrome(String str){
        //step0: turn the str to lower cases
        str = str.toLowerCase();
        
        String nonLetters = ",.:;()[]{}!@#$%^&* ";
        
        String str1=""; //store the string with all the nonletters removed
        
        //step 1: remove the nonLetters from the input string
        String rev = "";// store the reverse of str1
        
        for(int i=0; i<str.length();i++){
            if(!nonLetters.contains(str.substring(i,i+1)))
                str1 = str1+str.substring(i,i+1);
       
        }
        
        //Step 2: reverse the str
        for (int j = str1.length()-1; j>=0; j--){
        
            rev = rev+str1.substring(j,j+1);
        
        }
        
        //Step 3: compare res with the str1 to see whether they equal
        if (rev.equals(str1))
            return true;
        return false;
        
    } 
    public static void main (String [] args){
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        System.out.print(isPalindrome(str));
    }
}
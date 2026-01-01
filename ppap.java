import java.util.Scanner;
public class ppap{
    public static String ppap(String obj, String obj2){
        String start = "";
        
        String phrase1 = "I have a " + obj + ", " + "I have a " + obj2 + ".";
        return phrase1;
    }
    public static String combine(String obj, String obj2){
        char first=Character.toUpperCase(obj2.charAt(0));
        String rest=obj2.substring(1,obj2.length());
        String result = "Uh! " + first + rest + obj + ".";
        return result;
    }
    public static void main(String [] args){
        Scanner in = new Scanner(System.in);
        String str1 = in.nextLine();
        Scanner in2 = new Scanner(System.in);
        String str2 = in.nextLine();
        System.out.println(ppap(str1,str2));
        System.out.println(combine(str1,str2));
    }
}
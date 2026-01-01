import java.util.Scanner;
public class pigLatin{
    public static String pigLatin_aWord(String aWord){
        String res="";
        if(aWord.length()<=2)
            return aWord;
        
        res= res+aWord.substring(1) + aWord.charAt(0) + "ay";
        
        return res;
    }
    public static String pigLatin(String msg){
        String res="";
        if(!msg.contains(" ")){
            return pigLatin_aWord(msg);
        }
        
        int index=msg.indexOf(" ");//trace msg
        res = pigLatin_aWord(msg.substring(0,index));
        int next=0;
        while(index<msg.length()){
            next=msg.indexOf(" ", index+1);
            if(next==-1){ 
                return res=res+" "+pigLatin_aWord(msg.substring(index+1));
            }
            
            res = res+" "+pigLatin_aWord(msg.substring(index+1, next));
            index=next+1;
            
            
        }
        return res;
    }
    public static void main (String [] args){
        Scanner in = new Scanner(System.in);
        String word = in.nextLine();
        System.out.println(pigLatin(word));
    }
}
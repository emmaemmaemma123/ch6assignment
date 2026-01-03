import java.util.Scanner;
public class binary{
    public static String convertToBinary (int num){
        String res="";
        int div=num/2;
        while(div!=0){
            if(div%2==0){
                res=0+res;
            } else {
                res=1+res;
            }
            div=div/2;
            num = div;
        } 
        if(num%2==0){
            res=res+0;
        } else {
            res=res+1;
        }
        return res;
    }
    public static void main (String [] args){
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        System.out.println(convertToBinary(num));
    }
}
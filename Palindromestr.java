import java.util.Scanner;

public class Palindromestr {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int rev=0;
        for(int i=n;i>0;){
            int rem=i%10;
            rev=rev*10+rem;
            i=i/10;
        }
        if(n==rev){
            System.out.println("its a palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }
}

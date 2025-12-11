import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number");
        int n=sc.nextInt();
        int n1=n,temp,palin=0;
        while(n>0)
        {
            temp=n%10;
            palin=palin*10+temp;
            n=n/10;
        }
        if(n1==palin)
            System.out.println("Entered number is palindrome");
        else
            System.out.println("Entered number is not palindrome");
    }
}

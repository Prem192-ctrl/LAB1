import java.util.Scanner;
public class grade {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks: ");
        float g=sc.nextFloat();
        if(g>=90&&g<=100){
            System.out.println("Grade: O");
        } else if (g>=80&&g<=89) {
            System.out.println("Grade E");

        }
        else if(g>=70&&g<=79){
            System.out.println("Grade A");
        } else if (g>=60 && g<=69) {
            System.out.println("Grade B");
        } else if (g>=50&&g<=59) {
            System.out.println("Grade: C");
        }
        else if(g>=40&&g<=49){
            System.out.println("Grade: D");
        }
        else if(g<=39){
            System.out.println("Grade: F");
        }
        else{
            System.out.println("Invalid");
        }

    }
}

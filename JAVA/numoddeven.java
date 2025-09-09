import java.util.Scanner;
public class numoddeven{

    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number");
        int number=scan.nextInt();
        if(number%2==0){
            System.out.println("Number is an even number");
        }
        else{
            System.out.println("Number is an odd number");
        }
        scan.close();
    }
}
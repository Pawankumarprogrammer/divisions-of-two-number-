import java.util.Scanner;

public class division {

        public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Take two number to users");

        System.out.print("enter first number=");
        int num1=sc.nextInt();
        System.out.print("enter second number=");
        int num2=sc.nextInt();

        int div=num1/num2;

        System.out.println("division of "+num1+"  and  "+num2+" = "+div);


    }
}
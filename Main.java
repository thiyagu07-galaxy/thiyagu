import java.util.Scanner;
public class Main {
    public static void main(String[] a){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.print("Enter First Number:");
            
        int a1 = sc.nextInt();
            System.out.print("Enter Second Number:");
            int b = sc.nextInt();
            int result=a1/b;
            System.out.println("Result="+result);
        }catch (ArithmeticException e){
            System.out.println("divisible is not applicable");
        }
    }
}

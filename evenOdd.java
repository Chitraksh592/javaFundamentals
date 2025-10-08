import java.util.Scanner;
public class evenOdd {
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the number a: ");
        int a = s.nextInt();
        System.out.println("Enter the number b: ");
        int b = s.nextInt();
        if(a==b){
            System.out.println("equal");
        }else if(a>b){
            System.out.println("a is greater than b");
        }else{
            System.out.println("b is greater than a");
        }
    }
}

import java.util.Scanner;
public class multiplicationTable {
    public static void main(String []args){
        //Q3: Multiplication table of number n:
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want a multiplication table of: ");
        int n = sc.nextInt();

        int i;
        for(i = 0; i<=10; i++){
            System.out.println(n*i);
        }
    }
}

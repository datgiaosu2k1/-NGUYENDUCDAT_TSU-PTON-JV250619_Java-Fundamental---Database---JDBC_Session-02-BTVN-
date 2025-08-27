import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println(" nhập số n: ");
       int n = sc.nextInt();
       int sum = 0;
        if(n<=0){
            n=n*(-1);
        }
        sum =0;
        while(n>0){
            int lastNumber = n%10;
            sum = sum + lastNumber;
            n = n/10;

        }
        System.out.println("Tong cac chu so la: " + sum);
        }
    }

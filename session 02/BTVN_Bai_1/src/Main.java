import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        Scanner sc = new Scanner(System.in);
        // nhập số nguyên n người dùng nhập từ bàn phím
        System.out.println("nhập số n cần kiểm tra");
        int n = sc.nextInt();
        if (n == 0) {
            System.out.println("số 0 ko phải là số chẵn cũng không phải là số lẻ");
        } else if (n % 2 == 0) {
            System.out.println("số bạn nhập vào là số chẵn");
        } else {
            System.out.println("số bạn nhập vào là số lẻ");
        }
    }


    }

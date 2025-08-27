import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N;

        // Yêu cầu nhập số nguyên dương hợp lệ
        do {
            System.out.print("Nhap so nguyen duong N: ");
            N = sc.nextInt();
            if (N <= 0) {
                System.out.println("So nhap vao khong hop le. Vui long nhap lai!");
            }
        } while (N <= 0);

        System.out.println("Cac so Armstrong tu 0 den " + N + " la:");

        // Duyệt từ 0 đến N
        for (int i = 0; i <= N; i++) {
            if (isArmstrong(i)) {
                System.out.print(i + " ");
            }
        }


    }

    public static boolean isArmstrong(int num) {
        int original = num;
        int sum = 0;
        int digits = String.valueOf(num).length();

        while (num > 0) {
            int digit = num % 10;
            sum += Math.pow(digit, digits);
            num /= 10;
        }

        return sum == original;
    }
}
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập 3 cạnh
        System.out.print("Nhap canh a: ");
        int a = sc.nextInt();
        System.out.print("Nhap canh b: ");
        int b = sc.nextInt();
        System.out.print("Nhap canh c: ");
        int c = sc.nextInt();

        // Kiểm tra điều kiện tam giác
        if (a + b > c && a + c > b && b + c > a) {
            // Phân loại tam giác
            if (a == b && b == c) {
                System.out.println("Day la tam giac deu");
            } else if (a == b || b == c || a == c) {
                System.out.println("Day la tam giac can");
            } else if (a * a + b * b == c * c ||
                       a * a + c * c == b * b ||
                       b * b + c * c == a * a) {
                System.out.println("Day la tam giac vuong");
            } else {
                System.out.println("Day la tam giac thuong");
            }
        } else {
            System.out.println("Ba canh khong tao thanh tam giac.");
        }

        
    }
}
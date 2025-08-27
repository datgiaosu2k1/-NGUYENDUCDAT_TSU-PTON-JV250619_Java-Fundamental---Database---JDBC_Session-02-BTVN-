import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập tháng để xác định số ngày có trong tháng");
        int n = sc.nextInt();
        switch (n) {
            case 1:
                System.out.println("Thang 1 - Co 31 ngay");
                break;
            case 2:
                System.out.println("Thang 2 - Co 28 hoac 29 ngay");
                break;
            case 3:
                System.out.println("Thang 3 - Co 30 ngay");
                break;
            case 4:
                System.out.println("Thang 4 - Co 31 ngay");
                break;
            case 5:
                System.out.println("Thang 5 - Co 30 ngay");
                break;
            case 6:
                System.out.println("Thang 6 - Co 30 ngay");
                break;
            case 7:
                System.out.println("Thang 7 - Co 31 ngay");
                break;
            case 8:
                System.out.println("Thang 8 - Co 31 ngay");
                break;
            case 9:
                System.out.println("Thang 9 - Co 30 ngay");
                break;
            case 10:
                System.out.println("Thang 10 - Co 31 ngay");
                break;
            case 11:
                System.out.println("Thang 11 - Co 30 ngay");
                break;
            case 12:
                System.out.println("Thang 12 - Co 31 ngay");
                break;
            default:
                System.out.println("bạn nhập không hợp lệ vui lòng không tào lao!.");
                break;
        }

    }
}
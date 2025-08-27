import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập số n bạn muốn");
        int n = sc.nextInt();
        String dayname ="";
        switch (n) {
            case 1:
                dayname = "chủ nhật";
                break;
            case 2:
                dayname = "thứ 2";
                break;
            case 3:
                dayname = "thứ 3";
                break;
            case 4:
                dayname = "thứ tư";
                break;
            case 5:
                dayname = "thứ năm";
                break;
            case 6:
                dayname = "thứ sáu";
                break;
            case 7:
                dayname = "thứ bảy";
                break;
            default:
                System.err.println("số bạn nhập vào không hợp lệ");
                break;

        }
        System.out.println("hôm nay là: "+ dayname);


    }
}
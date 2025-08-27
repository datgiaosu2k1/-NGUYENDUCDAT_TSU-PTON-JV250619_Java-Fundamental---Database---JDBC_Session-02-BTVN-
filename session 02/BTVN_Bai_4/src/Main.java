import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = -1;   // gán tạm giá trị sai để vòng lặp chạy ít nhất 1 lần

        do {
            System.out.print("Nhap tuoi cua ban: ");

            // Kiểm tra có phải số nguyên không
            if (!sc.hasNextInt()) {
                System.out.println("Vui long nhap vao mot so nguyen va lon hon 0.");
                sc.next(); // bỏ qua giá trị sai
                continue;  // quay lại vòng lặp
            }

            age = sc.nextInt();

            if (age <= 0) {
                System.out.println("Vui long nhap vao mot so nguyen va lon hon 0.");
            }

        } while (age <= 0);

        System.out.println("Tuoi cua ban la " + age + " !");
        sc.close();
    }
}
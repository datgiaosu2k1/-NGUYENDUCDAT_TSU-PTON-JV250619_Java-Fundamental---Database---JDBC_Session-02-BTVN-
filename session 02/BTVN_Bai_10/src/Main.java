//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Nhap so nguyen duong N: ");
        int N = sc.nextInt();

        if (N <= 0) {
            System.out.println("So nhap vao khong hop le!");
            sc.close();
            return;
        }

        System.out.println("Cac so Happy tu 1 den " + N + " la:");

        for (int i = 1; i <= N; i++) {
            int num = i;
            java.util.HashSet<Integer> seen = new java.util.HashSet<>();

            while (num != 1 && !seen.contains(num)) {
                seen.add(num);
                int sum = 0;
                while (num > 0) {
                    int digit = num % 10;
                    sum += digit * digit;
                    num /= 10;
                }
                num = sum;
            }

            if (num == 1) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}
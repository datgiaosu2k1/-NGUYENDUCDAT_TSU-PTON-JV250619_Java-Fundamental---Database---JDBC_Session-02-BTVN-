import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
 Scanner sc =  new Scanner(System.in);
 System.out.println("nhận số n và tớ sẽ tính tổng từ 1 đến n của cậu nhâp");
 int n = sc.nextInt();
    if(n<=0){
        System.err.println("số bạn nhập vào không hợp lệ!!! ");

    }else{
        int sum = 0;
        for( int i = 1; i <= n; i++){
            sum  = sum + i;
        }
        System.out.println("tổng số bạn nhập vào là: "+ sum);
    }
    }
}
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // tạo 2 biến mà người dùng nhập vào
        Scanner input = new Scanner(System.in);
        int a,b;
        System.out.println("nhập giá trị bắt đầu: ");
        a = input.nextInt();
        System.out.println("nhập giá trị kết thúc: ");
        b = input.nextInt();
        // kiểm tra điều kiện
        if( a < b){
            //tịn tổng các số chẵn
            int sum = 0;
            for(int i = a; i <= b; i++){
                if( i%2 ==0){
                    sum = sum + i;
                }
            }
            System.out.println("tổng thu được sau khi tính toán là: "+ sum);

        }else{
            System.err.println("bạn nhập số a lớn hơn số b nên ko thể bắt đầu chương trình chạy");
        }

        }
    }

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tử số 1: ");
        int tu1 = sc.nextInt();
        System.out.print("Nhập mẫu số 1: ");
        int mau1 = sc.nextInt();
        System.out.print("Nhập tử số 2: ");
        int tu2 = sc.nextInt();
        System.out.print("Nhập mẫu số 2: ");
        int mau2 = sc.nextInt();

        int tongTu = (tu1 * mau2) + (tu2 * mau1);
        int tongMau = mau1 * mau2;

        System.out.printf("Phân số 1 = %d/%d%n", tu1, mau1);
        System.out.printf("Phân số 2 = %d/%d%n", tu2, mau2);
        System.out.println("--- Kết quả ---");
        System.out.printf("Tổng = %d/%d%n", tongTu, tongMau);
    }
}
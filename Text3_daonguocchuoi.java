package Assignment7;

import java.util.Scanner;

public class Text3_daonguocchuoi {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap chuoi:");
        String s = scanner.nextLine();
        String reversed = " ";
        for (int i = s.length() - 1; i >= 0; i--) {
            reversed += s.charAt(i);                  //Lấy ký tự tại vị trí i và nối vào cuối chuỗi reversed.
        }
        System.out.print("Chuoi sau dao nguoc la:" + reversed);
    }
}

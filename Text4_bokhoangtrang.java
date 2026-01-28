package Assignment7;

import java.util.Scanner;

public class Text4_bokhoangtrang {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String s = scanner.nextLine();
        s = s.trim();                 // xóa khoảng trắng đầu và cuối
        s = s.replaceAll("\\s+", " "); // thay nhiều khoảng trắng bằng 1

        System.out.println("Chuoi sau khi xu ly: " + s);
    }
}

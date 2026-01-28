package Assignment7;

import java.util.Scanner;

public class Text1_demkitutrongchuoi {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap chuoi:");
        String s = scanner.nextLine();
        int count = s.length();
        System.out.print("So ki tu trong chuoi la:" + count);
    }
}

package Assignment7;

import java.util.Scanner;

public class Text5_demsolanxuathien {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String s = scanner.nextLine();
        System.out.print("Nhap ky tu can dem: ");
        char n = scanner.next().charAt(0);
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == n) {
                count++;
            }
        }

        System.out.println("So lan xuat hien cua " + n + " la: " + count);
    }
}

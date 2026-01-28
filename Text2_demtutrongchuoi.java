package Assignment7;

import java.util.Scanner;

public class Text2_demtutrongchuoi {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap chuoi:");
        String s = scanner.nextLine();
        String[] word = s.split("\\s+");                  //split() :tách chuỗi
                                                          //\\s+:tách theo 1 hoặc nhiều khoảng trắng
        System.out.print("So tu trong chuoi la:" + word.length);
    }
}

package packvolkovpr1;

import java.util.Scanner;

public class Ex7 {
    public static void main(String[] args) {
        System.out.print("Введите число ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        int factorial=1;
        for (int i = 1; i<=a; i++) {
            factorial=factorial*i;
        }
        System.out.println("Факториал "+a + ": " + factorial);
    }
}

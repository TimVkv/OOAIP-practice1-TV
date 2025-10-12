//3-е задание
package packvolkovpr1;

import java.util.Scanner;

public class Ex3 {

    public static void main(String[] args) {
        int[] massive =new int[5];
        Scanner sc = new Scanner(System.in);

        for(int i=0; i <massive.length; i++) {
            System.out.print("Введите значение ");
            int value = sc.nextInt();
            massive[i] = value;
        }
        int sum= massive[0]+massive[1]+massive[2]+massive[3]+massive[4];
        System.out.println("Сумма "+sum);

        int avgarifm=sum/5;
        System.out.println("Ср значение "+avgarifm);
    }
}
package packvolkovpr1;

import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {

            int[] massive =new int[5];
            Scanner sc = new Scanner(System.in);
        {
            int i = 0;
            while (i < massive.length) {
                System.out.print("Введите значение ");
                int value = sc.nextInt();
                massive[i] = value;
                i++;
            }
            int sum = massive[0] + massive[1] + massive[2] + massive[3] + massive[4];
            System.out.println("Сумма " + sum);
        }
        {
            int min = massive[0];
            for (int i = 0; i < massive.length; i++) {
                if (massive[i] < min)
                    min = massive[i];
            }
            System.out.println("Minimal " + min);
        }
        int max = massive[4];
        for (int i = 0; i > massive.length; i++) {
            if (massive[i] > max)
                max = massive[i];
        }
        System.out.println("Maximal " + max);


    }
}

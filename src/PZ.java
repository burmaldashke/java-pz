import java.util.Arrays;
import java.util.Scanner;

public class PZ {
    public static void main(String[] args){
        /* ЗАВДАННЯ 1
        int a = 10;
        int b = 2;
        System.out.println("Додавання = "+ (a+b));
        System.out.println("Віднімання = "+ (a-b));
        System.out.println("Множення = "+ (a*b));
        System.out.println("Діленння = "+ (a/b));
        */

        /* ЗАВДАННЯ 2
        int a = 38;
        int b = 5;
        System.out.println("Остача = " + (a%b));
        */

        /* ЗАВДАННЯ 3
        int a = 23;
        int b = 34;
        int c = 54;
        System.out.println("Середне арифметичне = " + (a+b+c)/3);
         */

        /* ЗАВДАННЯ 4
        double radius = 23;
        double S = Math.PI * radius * radius;
        System.out.println("Площа = " + S);
        */

        /* ЗАВДАННЯ 5
        int a = 4;
        int b = 8;
        double DEBIL = Math.pow(a,b);
        System.out.println("Відповідь = " + DEBIL);
         */

        /* ЗАВДАННЯ 6
        int a = 15;
        double DEBIL = Math.sqrt(15);
        System.out.println(DEBIL);
         */

        /* ЗАВДАННЯ 7
        int a = 42;
        int b = 122;

        int DEBIL = Math.max(a,b);
        System.out.println("BIG = " + DEBIL );
         */


        /* ЗАВДАННЯ 8
        double a = 6.7;
        System.out.println(Math.ceil(a));
        System.out.println(Math.floor(a));
        */

        /* ЗАВДАННЯ 9
        double PRICE = 42.5;
        int KILKIST = 5;
        System.out.println("Вартість = " + KILKIST*PRICE);
         */

        /* ЗАВДАННЯ 10
        double cecil = 27.5;
        double F = (cecil * 9/5) + 32;
        System.out.println(F);
         */

        Scanner scanner = new Scanner(System.in);

        /* ЗАВДАННЯ 11
        System.out.print("Введіть перше число");
        int a = scanner.nextInt();
        System.out.print("Введіть друге число");
        int b = scanner.nextInt();
        System.out.println(a+b);
        */

        /* ЗАВДАННЯ 12
        System.out.print("Як тебе звати?    ");
        String name = scanner.nextLine();
        System.out.print("Скільки тобі років?   ");
        int age = scanner.nextInt();
        System.out.println("Привіт, " +name+"! Тобі " +age+ " років." );
         */

        /* ЗАВДАННЯ 13
        System.out.print("Переше число  ");
        int a = scanner.nextInt();
        System.out.print("Друге число   ");
        int b = scanner.nextInt();
        System.out.print("Залишок   " + a%b);
         */


        /* ЗАВДАННЯ 14
        System.out.print("Введіть радіус кола ");
        double a = scanner.nextDouble();
        double S = Math.PI * Math.pow(a,2);
        System.out.println(S);
        */

        /* ЗАВДАННЯ 15
        System.out.print("Введіть число ");
        int a = scanner.nextInt();
        if (a % 2 == 0) {
            System.out.print("Число парне");
        } else {
            System.out.print("Число непарне");
        }
        */

        /* ЗАВДАННЯ 16
        System.out.println("Введіть перше   ");
        int a = scanner.nextInt();
        System.out.println("Введіть друге   ");
        int b = scanner.nextInt();
        System.out.println("Введіть третє   ");
        int c = scanner.nextInt();
        double D = Math.pow(b,2) - 4*a*c;
        System.out.println("Дискримінант =  "+ D);
         */

        /* ЗАВДАННЯ 17
        System.out.println("Перше число ");
        double a = scanner.nextDouble();
        System.out.println("Друге число ");
        double b = scanner.nextDouble();
        double min = Math.min(a,b);
        System.out.println("Мінімальне число =  " + min);
         */

        /* ЗАВДАННЯ 18
        System.out.println("Довжина ");
        int a = scanner.nextInt();
        System.out.println("Ширина ");
        int b = scanner.nextInt();
        double S = a*b;
        System.out.println("Площа  =  " +S);
        double P = (a*b)*2;
        System.out.println("Периметр   =   " +P);
         */

        /* ЗАВДАННЯ 19
        System.out.println("Введіть число");
        int a = scanner.nextInt();
        a += 10;
        System.out.println("Число  - "+ a);
         */

        /* ЗАВДАННЯ 20
        System.out.println("Введіть числа  =   ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        int d = scanner.nextInt();
        System.out.println("Сумма чисел - " + (a+b+c+d));
         */

        /* ЗАВДАННЯ 21
        System.out.println("Введіть число -");
        int a = (int) scanner.nextDouble();
        System.out.println(a);
         */

        /* ЗАВДАННЯ 22
        System.out.println("Введіть число   -");
        int a = scanner.nextInt();
        double b = a/2.0;
        System.out.println("Результат  =   "+ b);
         */

        /* ЗАВДАННЯ 23
        System.out.print("Введіть катет 1   ");
        int a = scanner.nextInt();
            System.out.print("Введіть катет 2   ");
        int b = scanner.nextInt();
        double c = Math.sqrt(Math.pow(a,2)+Math.pow(b,2));
        System.out.print("Гіпотенуза =    "+c);
         */

        /* ЗАВАДННЯ 24
        System.out.println("Введіть число");
        int n = scanner.nextInt();
        int a = (int) (Math.random() * n);
        System.out.println(a);
         */

        /* ЗАВАДННЯ 25
        int[] zet = {2,4,1,6,9};
        int sum = zet[0]+zet[4];
        System.out.println(sum);
         */

        /* ЗАВАДННЯ 26
        int[] a = new int [10];
        for (int i = 0; i < a.length; i++) {
            a[i] = (i);
        }
        System.out.println(Arrays.toString(a));
         */


        /* ЗАВДАННЯ 27
        double[] adam = {4.4,2.3,1.6,6.7,8.3};
        double total = 0;
        for (double num : adam);{
            total +=
         */

        int age = 20;
        String status = (age >= 18) ? "Доступ дозволено" : "Доступ заборонено";




        

    }



    }

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //1... 1.000.000
        //

        /*int schetchik = 1;

        while (schetchik <= 10) {
            if (schetchik % 2 == 0) {
                System.out.println("четное");
            }

            schetchik++;
        }*/

        // от 1 до 50 найти 35 остальные не выводить

        int i = 1;
        while (i <= 50) {
            if (i == 35) {
                System.out.println(i);
                break;
            }
            i++;
        }
        // от 1 до 50 найти все нечетные числа тремя способами

        /*int j = 1;
        while (j <=50) {
            1 способ
            if (j % 2 ==1) {
                System.out.println("нечетное" + j);
            }
            j++;
            /*if (j % 2 ==0) {
                continue;
            }
            System.out.println("нечетное" + j);
            j++;

            System.out.println(j);
            j = j + 2;*/
        for (
                int j = 1;
                j <= 50;
                j = j + 2
        ) {
            System.out.println("нечетные числа" + j);
        }

        double a = 10;
        double b = 7;
        double c = -17;

        double d = Math.pow(b, 2) - 4 * a * c;

        if (d < 0) {
            System.out.println("idi nahuiy");
        } else if (d == 0) {
            double x = (-1 * b) / (2 * a);
            System.out.println(x);
        } else if (d > 0) {
            double x1 = (-1 * b + Math.sqrt(d)) / (2 * a);
            double x2 = (-1 * b - Math.sqrt(d)) / (2 * a);
            System.out.println(x1 + ":" + x2);

        }

        //найти трехзначные числа чьи квадраты оканчивабтся тремя цифрами
        //255^2=...255
        //найти все трехзначные числа, кратные семи
        // у которых сумма цифр также кратна семи
        //дано натуральное число, получить все его делители, найти их сумму
        for (int n = 100; n <= 999; n++) {
            int kvadrat = n * n;

            int LastTriCifri = kvadrat % 1000;

            if (LastTriCifri == n) {
                System.out.println(n);
            }


        }

        for (int n = 100; n <= 999; n++) {
            if (n % 7 == 0) {

                int sum = 0;
                int copyn = n;

                while (copyn > 0) {
                    sum += copyn % 10;
                    copyn /= 10;
                }

                if (sum % 7 ==0) {
                    System.out.println(sum);
                }
            }
        }

        int n = 153232;

        for (int delitel = 1; delitel <= n; delitel++) {
            if (n % delitel == 0) {
                System.out.println("Делитель: " + delitel);
            }
        }ав

    }
}
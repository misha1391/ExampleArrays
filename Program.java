import java.util.ArrayList;
import java.util.Scanner;

public class Program {
    static int sum(ArrayList<Integer> a) {
        int sum = 0;

        for (var i : a) {
            sum += i;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int numbers[] = new int[5]; // Создание пустого массива(изначально все значения = 0)
        // numbers[0] = 10;
        // numbers[1] = 8;
        // numbers[2] = 9;
        // numbers[3] = 1;
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = in.nextInt();
        }
        for (int i : numbers) {
            System.out.println(i); // numbers[4] == 0
        }
        String grid[][] = {
                { "Дениз", "Рахим" },
                { "Ксюша", "Миша" }
        };
        for (var y : grid) {
            for (var x : y) {
                System.out.println(x);
            }
        }
        ArrayList<String> names = new ArrayList<String>(5);
        for (int i = 0; i < 5; i++) {
            names.add(in.next());
        }
        System.out.println(names);

        ArrayList<Integer> numberss = new ArrayList<Integer>();
        numberss.add(3);
        numberss.add(2);
        numberss.add(3);
        numberss.add(4);
        System.out.println(sum(numberss));
    }
}
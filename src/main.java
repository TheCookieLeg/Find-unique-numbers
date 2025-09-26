import java.util.ArrayList;

public class main {
    static int[] numbers = {1, 2, 2, 3, 4, 4, 4, 4, 4, 5, 6, 6, 6};
    static ArrayList<Integer> uniqueNumbers = new ArrayList<Integer>();
    public static void main(String[] args) {
        for (int number : numbers) {
            if (!uniqueNumbers.contains(number)) {
                uniqueNumbers.add(number);
                System.out.print(number + " ");
            }
        }
    }
}

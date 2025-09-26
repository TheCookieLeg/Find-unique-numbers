import java.util.ArrayList;

public class main {
    static int[] numbers = {7, 4, 2, 3, 4, 2, 1, 2, 2, 3, 4, 4, 4, 4, 4, 5, 6, 6, 6};
    static ArrayList<Integer> uniqueNumbers = new ArrayList<Integer>();
    public static void main(String[] args) {
        for (int number : numbers) {
            if (!uniqueNumbers.contains(number)) {
                uniqueNumbers.add(number);
            }
        }
        uniqueNumbers.sort(null);
        for (int number : uniqueNumbers) {
            System.out.print(number + ", ");
        }
    }
}

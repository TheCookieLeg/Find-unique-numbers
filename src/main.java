import java.util.ArrayList;

public class main {
    static int[] numbers = {38, 34, 42, 36, 36, 31, 37, 7, 26, 36, 31, 37, 7, 26, 7, 26, 37, 35, 31, 35, 2, 37, 22, 6, 27, 12, 44, 43, 1, 30, 18, 23, 3, 23, 29};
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

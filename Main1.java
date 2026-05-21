public class Main1 {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        try {
            int value = numbers[4]; 
            System.out.println("Value: " + value);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Attempted to access an index that is out of bounds.");
        }
    }
}

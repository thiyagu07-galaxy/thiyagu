import java.util.Scanner;

public class OddEven {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
if (sc.hasNextInt()) {
int n = sc.nextInt();
if (n > 0) {
int[] arr = new int[n];
int evenCount = 0;
int oddCount = 0;
for (int i = 0; i < n; i++) {
if (sc.hasNextInt()) {
arr[i] = sc.nextInt();
if (arr[i] % 2 == 0) {
evenCount++;
} else {
oddCount++;
}
}
}
System.out.println("Even = " + evenCount);
System.out.println("Odd = " + oddCount);
}
}
sc.close();
}
}

import java.util.Scanner;

public class Arr {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
if (sc.hasNextInt()) {
int n = sc.nextInt();
if (n > 0) {
int[] arr = new int[n];
for (int i = 0; i < n; i++) {
if (sc.hasNextInt()) {
arr[i] = sc.nextInt();
}
}
int max = arr[0];
for (int i = 1; i < n; i++) {
if (arr[i] > max) {
max = arr[i];
}
}
System.out.println(max);
}
}
sc.close();
}
}

import java.util.Scanner;

public class Palindrome {
c static void (String[] args) {
Scanner sc = new Scanner(System.in);
if (sc.hasNextInt()) {
int n = sc.nextInt();
if (n >= 0) {
int original = n;
int reversed = 0;
while (n > 0) {
int digit = n % 10;
reversed = (reversed * 10) + digit;
n = n / 10;
}
if (original == reversed) {
System.out.println("Palindrome");
} else {
System.out.println("Not Palindrome");
}
}
}
sc.close();
}
}

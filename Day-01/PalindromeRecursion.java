import java.util.Scanner;
class PalindromeRecursion {
    static int reverse(int n, int rev) {
        if (n == 0) {
            return rev;
        }
        int rem = n % 10;
        rev = rev * 10 + rem;
        return reverse(n / 10, rev);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int result = reverse(n, 0);
        if (n == result) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not a Palindrome Number");
        }
    }
}

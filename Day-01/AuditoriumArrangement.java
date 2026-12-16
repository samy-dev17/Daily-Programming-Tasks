import java.util.Scanner;
public class AuditoriumArrangement{
    static long countArrangements(int n) {
        if (n == 0 || n == 1)
            return 1;
        return n * countArrangements(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long result = countArrangements(n);
        System.out.println(result);
        sc.close();    }
}

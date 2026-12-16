import java.util.Scanner;
public class AncientTempleStaircase {
    static int countLamps(int n) {
        if (n == 0)
            return 0;
        return n + countLamps(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(countLamps(n));
        sc.close();
    }
}

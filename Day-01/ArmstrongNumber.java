import java.util.*;
public class ArmstrongNumber{
  public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    int temp=a;
    int n = a , sum = 0;
    int count=0;
    while(a!=0){
     count++;
     a/=10;
    }
    while(n!=0){
      int b =n%10;
      sum = sum + ((int)Math.pow(b,count));
      n/=10;
    }
    if(temp==sum){
      System.out.println("Armstrong Number");
    }
    else{
      System.out.println("Not Armstrong Number");
    }
  }
}
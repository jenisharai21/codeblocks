import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int rev=0;
        for(int i =1; i<=num;i++){
            int r= num%10;
            rev = rev*10+r;
            num/=10;
        }
        System.out.println(rev);
    }

}

//you have to take two variales as an input first term a and common difference d.

import java.util.Scanner;

public class ap {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the value of a:");
        int a = sc.nextInt();
        System.out.println("enter the value of d:");
        int d = sc.nextInt();

        for(int i = 1; i<=50; i++){
            int term = a+(i-1)*d;
        System.out.println("the following series is:"+term);
        }
    }
}

import java.util.Scanner;

// public class simpleinterest {
//  public static void SI(int p,int r , int t){
//     int c = p*r*t;

//     System.out.println(c);
//  }   
//  public static void main(String[] args) {
//      Scanner sc = new Scanner(System.in);
//      int p = sc.nextInt();
//      int r = sc.nextInt();
//      int t = sc.nextInt();

//      SI(p, r, t);
//  }
// }

public class simpleinterest{
    public static int SI(int p , int r , int t) {
        int c =( p*r*t)/100;

        return c;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
     int r = sc.nextInt();
     int t = sc.nextInt();

     int c = SI(p,r,t);

     System.out.println(c);
    }
}

//sum of n natural no
// print even no from 1 to 10000
// sum of even no from 1 to 10000
// multiplication table of 7
// reverse of no 
// eg- 123
// output - 321

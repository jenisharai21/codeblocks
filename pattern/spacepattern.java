
 import java.util.Scanner;

public class spacepattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("row:");
        int r = sc.nextInt();

        int space= r-1;
        int star= 1;
        for(int i = 1; i<=r; i++){
            for(int j=1; j<=space; j++){
                System.out.print("  ");
            }
                for(int n =1; n<=star; n++){
                    System.out.print("* ");
                }
            System.out.println();
            space--;
            star++;   
            }
        }       
    }


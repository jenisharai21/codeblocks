
import java.util.Scanner;

public class nested {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n:");
        int n = sc.nextInt();

        if(n>=300 && n<=460){
            System.out.println("you won macbook");
            if(n>=300 && n<=380){
                System.out.println("model: M1");
            }else if( n>=381 && n<=460){
                System.out.println("model: M2 ");
            }
        } else if(n>=200 && n<=280){
            System.out.println("you won a pack of kurkure");
            if(n>=200 && n<=240){
                System.out.println("flavour: Chilli kurkure");
            }else if(n>=241 && n<=280){
                System.out.println("flavour: Onion kurkure");
            }
        }else if(n>=1100 && n<=1500){
            System.out.println("you won a cycle");
            if(n>=1100 && n<=1300){
                System.out.println("brand: avon");
            }else if(n>=1301 && n<=1500){
                System.out.println("brand : hero cycle");
            }
        }else if(n>=50 && n<=80){
            System.out.println("you won a bike");
            if(n>=50 && n<=65){
                System.out.println("model: bullet");
            }else if(n>=65 && n<=80){
                System.out.println("model: rajdoot");
            }
        }else{
            System.out.println("better luck next time !");
        }
    }
}

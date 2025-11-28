import java.util.Scanner;
import java.util.Random;
public class GuessingNumber{
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Random rand = new Random();
    int Numberguess = rand.nextInt(100)+1;
    int Userguess = 0 ;
    int attempt = 0 ;
    System.out.println("Guess  the number");
    System.out.println("number guess between 1 to 100");
    while(Numberguess!=Userguess){
        Userguess = sc.nextInt();
        attempt++;
        if(Userguess>Numberguess){
            System.out.println("its number too high");
        }
        else if(Userguess<Numberguess){
            System.out.println("its number too low");
        }
        else{
            System.out.println("the number is correct"+ Userguess);
            System.out.println("number attempt : " + attempt);
        }
    }
  }
}

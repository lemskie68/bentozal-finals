
/**
 * Write a description of class lem9 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class lem9
{
  public static void main(String [] args){
      Scanner sc = new Scanner(System.in);
      int num, sum = 0;

        System.out.println("Enter numbers (0 to stop):");

        while (true) {
            num = sc.nextInt();
            if (num == 0) {
                break;  
            }
            sum += num;
        }

        System.out.println("Sum = " + sum);
    }
}
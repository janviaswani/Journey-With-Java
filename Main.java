import java.util.*;
public class Main
{
  public static void main (String[]args)
  {
    // Declaring variables
    int age;
    // Taking age as input
    Scanner scan = new Scanner(System.in);
    System.out.println("Please Enter Your Age: ");
    age = scan.nextInt();
    // Condition for vote
    if(age>=18)
    {
        System.out.println("You are eligible for voting.");
    }
    else
    {
    System.out.println("You are not eligible for voting.");
    }
  }
}
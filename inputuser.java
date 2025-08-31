import java.util.Scanner;  // Import the Scanner class

public class inputuser {
  public static void main(String[] args) {
    Scanner myObj = new Scanner(System.in); 
    System.out.println("Enter username, age ");

    String userName = myObj.nextLine();  
    int age = myObj.nextInt();
    System.out.println("Username is: " + userName); 
    System.out.println("Age: " + age);
  }
}

    

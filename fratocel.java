import java.util.Scanner;

public class fratocel {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in); 
        System.out.println("number");
        int fra=sc.nextInt();
        int a = 5/9;
        int cel=(fra-32)*a;
        System.out.println(fra + " frehn " + "=" + cel + " celsius");
    }
}
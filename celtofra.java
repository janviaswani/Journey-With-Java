import java.util.Scanner;

public class celtofra {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in); 
        System.out.println("number");
        int cel=sc.nextInt();
        int a = 9/5;
        int fr = (cel * a)+32;
        System.out.println(cel + " celsius " + "=" + fr + " frehn");
    }
}

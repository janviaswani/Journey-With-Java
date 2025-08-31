public class ifelse2 {
    public static void main(String[] args) {
        int a = 56;
        int b = 69;
        int c = 20;
        if(a>b&&a>c){
            System.out.println("a is greatest");
            if(b>c){
                System.out.println(" b is greater than c  ");
            }
            else{
                System.out.println(" c is greater than b ");
            }
        }
        else if (b>a&&b>c){
            System.out.println("b is greatest ");
            if(a>c){
                System.out.println(" a is greater than c  ");
            }
            else{
                System.out.println(" c is greater than a ");
            }

        }
        else{
            System.out.println("c is greatest ");
            if(a>b){
                System.out.println(" a is greater than b  ");
            }
            else{
                System.out.println(" b is greater than a");
            }
        }
    }
}

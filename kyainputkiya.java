public class kyainputkiya {
   
        public static void main(String[] args) {
            char ch = '#'; // You can change this to test different characters
    
            if (Character.isLetter(ch)) {
                System.out.println(ch + " is an alphabet.");
            } else if (Character.isDigit(ch)) {
                System.out.println(ch + " is a digit.");
            } else {
                System.out.println(ch + " is a special character.");
            }
        }
    }
    

public class EvenOdd {
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }
    
    public static void main(String[] args) {
        System.out.println("10 juftmi? " + isEven(10));
        System.out.println("7 juftmi? " + isEven(7));
    }
}
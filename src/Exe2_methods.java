import java.util.Scanner;

public class Exe2_methods {


    public static void Q2(int x) {
        int even = 0;
        int odd = 0;
        while (x > 0) {
            int y = x % 10;
            x = x / 10;
            if (y % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
        if (even > odd) {
            System.out.println("there are more even numbers");
        } else if (odd > even) {
            System.out.println("there are more odd numbers");
        } else {
            System.out.println("they are equal");
        }
    }

    public static int reverse(int x) {
        int reverseX = 0;
        while (x != 0) {
            reverseX *= 10;
            reverseX += x % 10;
            x /= 10;
        }
        return reverseX;

    }

    public static int Q10(int x) {
        while (x > 9999 && x < 25000) {

            if (x * 4 == (reverse(x))) {
                return x * 4;
            }

            x++;
        }
        return x;
    }


    public static int merged(int x, int y) {
        int merged = 0;//0
        x = ((reverse(x)));//4321
        y = ((reverse(y)));//8765
        while (x != 0 || y != 0) {
            int digitOfX = x % 10;//1
            int digitOfY = y % 10;//5
            x = (x / 10);//432
            y = (y / 10);//876
            if (digitOfX != 0) {
                merged *= 10;//0
                merged += digitOfX;//0+1

            }
            if (digitOfY != 0) {
                merged *= 10;//10
                merged += digitOfY;

            }
        }
        return merged;
    }


    public static void main(String[] args) {
        for (int i = 999; i < 9900; i++) {
            int leftDigits=i/100;
            int rightDigits=i%100;
            if ((Math.pow((leftDigits + rightDigits), 2)) == i) {
                System.out.println(i);
            }
        }
    }
}



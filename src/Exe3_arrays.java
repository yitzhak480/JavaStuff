import java.util.Arrays;
import java.util.Scanner;

public class Exe3_arrays {
    public static void main(String[] args) {

        int[] arrWithZeros = {0, 0, 0, 5, 0, 2, 9, 2, 7};

        int n = remove_zeros(arrWithZeros, arrWithZeros.length);
        for (int i = 0; i < n; i++) {
            System.out.println(arrWithZeros[i]);
        }
        System.out.println(Arrays.toString(arrWithZeros));
    }


    //q2
    public static void countTheDigits(int num) {
        int[] counter = new int[10];
        while ((num != 0)) {
            int i = num % 10;
            counter[i]++;
            num /= 10;
        }
        for (int i = 0; i < 10; i++) {
            if (counter[i] == 0) {
                continue;
            }
            System.out.println("the digit " + i + " is in the number " + counter[i] + " times");
        }
    }


    //q3
    public static int findMissing(int[] array, int range) {
        int s = range * (range + 1) / 2;
        int sum = 0;
        for (int i = 0; i < array.length; i++) {

            sum += array[i];
        }
        int missing = s - sum;

        return missing;
    }

    //q4

    public static void countTheOnes(long binary) {

        int[] runs = new int[13]; // אינדקס = אורך הרצף
        int count = 0;

        while (binary > 0) {
            long digit = binary % 10; // לוקח את הספרה האחרונה1

            if (digit == 1) {
                count++; // ממשיך רצף
            } else { // digit == 0
//                if (count > 0) {
                runs[count]++; // סופר את הרצף שנגמר
                count = 0;     // מאפס
//                }
            }

            binary /= 10; // מסיר את הספרה האחרונה
        }

        // אם הרצף נגמר בדיוק בסוף (בלי אפס אחרי)
        if (count > 0) {
            runs[count]++;
        }

        // מדפיס את התוצאות
        for (int i = 1; i < runs.length; i++) {
            if (runs[i] > 0) {
                System.out.println("There are " + runs[i] + " runs of " + i + " ones");
            }
        }
    }

    public static boolean mid_max(float a, float b, float c) {
        if (b > a && b > c) {
            return true;
        }
        return false;
    }

    public static int count_peaks(int heights[], int size) {
        int counter = 0;
        for (int i = 1; i < size - 1; i++) {
            if (mid_max(heights[i - 1], heights[i], heights[i + 1])) {
                counter++;
            }
        }

        return counter;
    }


    public static int remove_zeros(int a[], int n) {
        int num = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] == 0) {
                num++;//ספירת אפסים
            } else {
                a[i-num]=a[i];//החלפת האחרון שהיה בו אפס במספר הנוכחי
            }
        }
        return n - num;
    }

}



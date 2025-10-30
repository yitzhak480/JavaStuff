

public class Exe4_matrixes {
    public static void main(String[] args) {

        // יצירת מטריצה אלכסונית שכל הערכים באלכסון הם 35
        int anty[][] = {{35, 0, 0, 0},
                {0, 35, 0, 0},
                {0, 0, 35, 0},
                {0, 0, 0, 35}};

        // בדיקה האם המטריצה היא מטריצה סקלרית
        System.out.println("boolean for the question is the matrix scalar is " + isMatrixScalar(anty));

        // יצירת מטריצה רגילה לצורך החלפת ערכי אלכסון בערכים המינימליים
        int[][] myNumbers = {{6, 2, 9, 4}, {4, 5, 6, 7}, {2, 8, 9, 8}, {3, 7, 9, 8}};
        diagonalIntoMin(myNumbers); // קריאה לפונקציה שמחליפה את האלכסון במינימום בכל שורה
    }


    // שאלה 11 – החלפת האלכסון במספר המינימלי בכל שורה
    public static void diagonalIntoMin(int[][] myNumbers) {

        int temp = 0; // משתנה זמני לשמירת ערך האלכסון
        for (int col = 0; col < myNumbers.length; col++) {
            int min = 999999999; // הגדרה התחלתית של מינימום גדול מאוד
            int index = 0; // מיקום הערך המינימלי בשורה

            // מציאת המספר הקטן ביותר בכל שורה
            for (int row = 0; row < myNumbers[col].length; row++) {
                if (min > myNumbers[col][row]) {
                    min = myNumbers[col][row];
                    index = row; // שמירת המיקום של המספר הקטן ביותר
                }
            }

            temp = myNumbers[col][col]; // שמירת המספר שבאלכסון
            myNumbers[col][col] = min; // הכנסת המינימום לאלכסון
            myNumbers[col][index] = temp; // החלפת המינימום עם הערך שהיה באלכסון
        }

        // הדפסת המטריצה לאחר השינויים
        for (int i = 0; i < myNumbers.length; i++) {
            for (int j = 0; j < myNumbers[i].length; j++) {
                System.out.print(myNumbers[i][j] + " ");
            }
            System.out.println();
        }
    }

    // שאלה 3 – בדיקה אם מטריצה היא אנטי-סימטרית
    public static boolean is_anti_symmetric(int[][] b) {
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b[i].length; j++) {
                if (b[i][j] != -b[j][i]) { // תנאי לאנטי-סימטריה
                    return false;
                }
            }
        }
        return true;
    }

    // שאלה 4 – בדיקה אם המטריצה היא משולשית תחתונה
    public static boolean islowerTriangle(int[][] b) {
        for (int i = 0; i < b.length; i++) {
            for (int j = i + 1; j < b[i].length; j++) { // בדיקה רק מעל האלכסון
                if (b[i][j] != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    // שאלה 5 – בדיקה אם המטריצה היא משולשית עליונה
    public static boolean isUpperTriangle(int[][] b) {
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < i; j++) { // בדיקה רק מתחת לאלכסון
                if (b[i][j] != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    // פונקציית עזר – בדיקה שכל הערכים באלכסון שווים
    public static boolean isDiagonalEquals(int[][] b) {
        int firstNum;

        for (int i = 0; i < b.length; i++) {
            firstNum = b[i][i]; // שמירת ערך האלכסון הראשון
            for (int j = 0; j < b.length; j++) {
                if (b[j][j] != firstNum) { // אם נמצא ערך אלכסון שונה
                    return false;
                }
            }
        }
        return true;
    }

    // שאלה 7 – בדיקה אם המטריצה סקלרית
    public static boolean isMatrixScalar(int[][] matrix) {
        // מטריצה סקלרית = גם עליונה, גם תחתונה וגם כל האלכסון זהה
        if ((islowerTriangle(matrix)) && isUpperTriangle(matrix) && isDiagonalEquals(matrix)) {
            return true;
        }
        return false;
    }
}





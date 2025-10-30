public class SandBox {
    public static void main(String[] args) {
        int[][] myNumbers = {{6, 2, 1, 4}, {4, 5, 6, 3}, {7, 8, 9, 2}, {3, 7, 1, 8}};//המטריצה

        int temp = 0;//הכרזת משתנה זמני
        for (int col = 0; col < myNumbers.length; col++) {
            int min = 999999999;
            int index = 0;
            for (int row = 0; row < myNumbers[col].length; row++) {//לולאה מקוננת כדי למצוא את המספר הכי נמוך בשורה, לשמור אותו במשתנה ולשמור את המיקום שלו עם index
                if (min > myNumbers[col][row]) {
                    min = myNumbers[col][row];
                    index = row;
                }
            }
            temp = myNumbers[col][col];//שמירת המספר שבאלכסון בתוך משתנה זמני
            myNumbers[col][col] = min;//הפיכת האלכסון למספר המינימלי
            myNumbers[col][index] = temp;//שינוי המיקום של המספר המינימלי והחלפתו במספר שהיה באלכסון
        }
        for (int i = 0; i < myNumbers.length; i++) {
            for (int j = 0; j < myNumbers[i].length; j++) {//ההדפסה
                System.out.print(myNumbers[i][j] + " ");
            }
            System.out.println();
        }
    }
}








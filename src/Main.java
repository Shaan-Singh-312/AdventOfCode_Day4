import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws FileNotFoundException{
        File f = new File("input.txt");
        Scanner s = new Scanner(f);

        String[][] data = new String[142][142];
        for (int i = 0; i < 142; i++){
            data[0][i] = " ";
        }
        for (int i = 0; i < 142; i++){
            data[141][i] = " ";
        }
        for (int i = 0; i < 142; i++){
            data[i][0] = " ";
        }

        for (int i = 0; i < 142; i++){
            data[i][141] = " ";
        }



        for (int i = 1; i < 141; i++){
           String[] x = s.nextLine().split("");
            System.arraycopy(x, 0, data[i], 1, 140);
        }
        int count = 0;

        for (String[] datum : data) {
            for (String string : datum) System.out.print(string);
            System.out.println();
        }

        int oldCount = -1;



        while (count != oldCount) {
            oldCount = count;
            for (int i = 1; i < 141; i++) {
                for (int j = 1; j < 141; j++) {
                    if (isOpen(data, i, j) < 4 && data[i][j].equals("@")) {
                        count++;
                        data[i][j] = ".";
                    }
                }
            }
        }

        System.out.println(count);



    }

    public static int isOpen(String[][] data, int i, int j){
        boolean top = data[i-1][j].equals("@");
        boolean topLeft = data[i-1][j-1].equals("@");
        boolean topRight = data[i-1][j+1].equals("@");
        boolean right = data[i][j+1].equals("@");
        boolean left = data[i][j-1].equals("@");
        boolean bottomLeft = data[i+1][j-1].equals("@");
        boolean bottom = data[i+1][j].equals("@");
        boolean bottomRight = data[i+1][j+1].equals("@");
        int runningCount = 0;
        if (top) runningCount ++;
        if (topLeft) runningCount ++;
        if (topRight) runningCount ++;
        if (bottomLeft) runningCount ++;
        if (bottom) runningCount ++;
        if (bottomRight) runningCount ++;
        if (right) runningCount ++;
        if (left) runningCount ++;
        return runningCount;

    }

}
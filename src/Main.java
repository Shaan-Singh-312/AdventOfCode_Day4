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
        for (int i = 1; i < 141; i++){
           data[i] = s.nextLine().split("");
        }
        int count = 0;

        for (int i = 1; i < 141; i++){
            for(int j = 1; j < 141; j++){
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
                if (runningCount < 4) count++;
            }
        }
        System.out.println(count);



    }

}
import java.util.Scanner;

public class pattern2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int row = in.nextInt();
        int cols = in.nextInt();
        for(int j = 0;j<row;j++){
            for(int i = 0; i < cols;i++){
            System.out.print("*");          // inner loop runs outer loop times thats it from 0 to rows 
                                                // inside inner loop prints * total times that we want (0 to cols)
        }
        System.out.println();
        }
        
    }
}

// code to solve rectangle or square pattern

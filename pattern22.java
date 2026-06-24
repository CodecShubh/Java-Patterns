public class pattern22 {
    public static void main(String[] args) {
        for(int row = 1;row<=5;row++){
            for(int col = 1;col<=5;col++){
                if(row == 1 || col == 5){
                     System.err.print("*");
                } else{
                    System.out.print(" ");
                }
                row--;
                col--;
            }
            System.out.println();
        }
    }
}

public class pattern17 {
    public static void main(String[] args) {
        for(int row = 1; row<=5;row++){
            for(int cols = 1;cols<=5;cols++){
                if(row == 1 || row == 5 || cols == 1 || cols == 5){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
             System.out.println();
        }
       
    }
}

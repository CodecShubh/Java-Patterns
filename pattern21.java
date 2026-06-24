public class pattern21 {
    public static void main(String[] args) {
        for(int i = 0;i<=5;i++){
            for(int j = 1;j<=(2*i -1);j++){
                if(j%2==1 && j > 0){
                    System.out.print(j + " ");
                }
            }
            System.out.println();
        }
    }
}

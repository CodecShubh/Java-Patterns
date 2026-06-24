public class pattern12 {
    public static void main(String[] args) {
        for(int row=1;row<=5;row++){
            if(row % 2 != 0){
                for(int col=1;col<=row;col++){
                    System.out.print(col);
                }
            }else {
                for(char ch='A';ch<'A' + row;ch++){
                    System.out.print(ch);
                }
            }
            System.out.println();
        }
    }
}

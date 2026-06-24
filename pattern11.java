public class pattern11 {
    public static void main(String[] args) {
    for(int row = 1;row<=4;row++){
        char ch;
        if(row%2 != 0){
            ch = (char) ('A' + row-1);
        }else{
            ch= (char) ('a' + row-1);
        }
        for(int col=1;col<=4;col++){
            System.out.print(ch);
        }
        System.out.println();
    }
}
}

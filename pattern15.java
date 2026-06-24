public class pattern15 {
    public static void main(String[] args) {
        for(int i = 1;i<=5;i++){
            for(char ch = 'a';ch<= ('d' - i) +1; ch++){
                System.out.print(ch);
            }
            System.out.println();
        }
    }
}

//inverted triangle
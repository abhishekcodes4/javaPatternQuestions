public class characterPttrn {
    public static void main(String[] args){
        /*
        3.Character pattern
         */

        char ch = 'a';
        for (int i=0; i<5; i++){
            for (int j=0; j<i; j++){
                System.out.print(ch+" ");
                ch++;
            }
            System.out.println();
        }
    }
}

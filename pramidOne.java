public class pramidOne {
    public static void main(String[] args){
        /*
        4.Pyramid-1
         */

        for(int i =0; i<5; i++){
            for(int j =i; j<5; j++){
                System.out.print(" ");
            }
            for (int k =0; k<(2*i-1); k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

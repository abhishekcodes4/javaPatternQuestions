public class butterflyPattern {
    public static void main(String[] args ){
         /*
        Butterfly pattern
         */

        int n =5;
        for (int i=1; i<=n; i++) {
            //Stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            //Space
            for (int j=1; j<=2*(n-i); j++) {
                System.out.print(" ");
            }
            //Stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();

        }


        for (int i=n; i>=1; i--){
            //Star
            for (int j=1; j<=i; j++){
                System.out.print("*");
            }
            //Space
            for (int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }

            for (int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

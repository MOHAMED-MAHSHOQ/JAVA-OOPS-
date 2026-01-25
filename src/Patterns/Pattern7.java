package Patterns;

public class Pattern7 {
    public void pattern(int n) {
//        for(int i=0;i<n;i++){
//            for(int j=0;j<n-i-1;j++){
//                System.out.print(" ");
//            }
//            for(int j=0;j<2*i+1;j++){
//                System.out.print("*");
//            }
//
//            for(int j=0;j<n-i-1;j++){
//                System.out.print(" ");
//            }System.out.println();
//        }
//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < i; j++) {
//                System.out.print(" ");
//            }
//            for (int j = 0; j<2*n-(2*i+1); j++) {
//                System.out.print("*");
//            }
//
//            for (int j = 0; j < i; j++) {
//                System.out.print(" ");
//            }
//            System.out.println();
//        }
//
// Outer loop for number of rows.
        for (int i = 1; i <= 2 * n - 1; i++) {

            // stars would be equal to the row no. uptill first half
            int stars = i;

            // for the second half of the rotated triangle.
            if (i > n) stars = 2*n-i;

            // for printing the stars in each row.
            for (int j = 1; j <= stars; j++) {
                System.out.print("*");
            }

            // As soon as the stars for each iteration are printed, we move to the
            // next row and give a line break otherwise all stars
            // would get printed in 1 line.
            System.out.println();
        }

    }
}

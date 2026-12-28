public class Patterns {

    // 1st. pattern
    public static void pattern1(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // 2nd. Pattern
    public static void pattern2(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // 3rd. pattern
    public static void pattern3(int n){
        for (int i = 1; i < n+1; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // 4th. pattern
    public static void pattern4(int n){
        for (int i = 1; i < n+1; i++) {
            for (int j = 1; j <= i ; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }

    // 5th.pattern
    public static void pattern5(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // 6th. pattern
    public static void pattern6(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= n-i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    
    // 7th. pattern
    public static void pattern7(int n){
        for (int i = 1; i < n+1; i++) {
            for (int j = 1; j <= n-i; j++) {
                System.out.print(("?"));
            }
            for (int k = 1; k <= 2*i-1; k++) {
                System.out.print("*");
            }
            for (int l = 1; l <= n-i ; l++) {
                System.out.print("?");
            }

            System.out.println();
        }
    }

    // 8th. pattern
    public static void pattern8(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("?");
            }
            for (int k = 0; k < 2*n-2*i-1; k++) {
                System.out.print("*");
            }
            for (int l = 0; l < i; l++) {
                System.out.print("?");
            }
            System.out.println();
        }
    }

    // 9th. pattern
    public static void pattern9(int n){
        for (int i = 1; i < n+1; i++) {
            for (int j = 1; j <= n-i; j++) {
                System.out.print(("?"));
            }
            for (int k = 1; k <= 2*i-1; k++) {
                System.out.print("*");
            }
            for (int l = 1; l <= n-i ; l++) {
                System.out.print("?");
            }

            System.out.println();
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("?");
            }
            for (int k = 0; k < 2*n-2*i-1; k++) {
                System.out.print("*");
            }
            for (int l = 0; l < i; l++) {
                System.out.print("?");
            }
            System.out.println();
        }
    }

    // 10th. pattern
//    public static void pattern10(int n){
//        for (int i = 1; i < n+1; i++) {
//            for (int j = 0; j < i; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//        for (int k = 1; k < n+2; k++) {
//            System.out.print("*");
//        }
//        System.out.println();
//        for (int l = 0; l < n; l++) {
//            for (int m = 0; m < n-l; m++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//    }

    // M2. of 10th pattern
    public static void pattern10(int n){
        for (int i = 1; i < 2*n; i++) {
            if(i <= n){
                for (int j = 0; j < i; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            else {
                for (int k = 0; k < 2*n-i; k++) {
                    System.out.print(("*"));
                }
                System.out.println();
            }
        }
    }

    // 11th. pattern
    public static  void pattern11(int n){
        int st = 1;
        for (int i = 0; i < n; i++) {
           if (i%2 == 0){
               st = 1;
           } else {
               st = 0;
           }
            for (int j = 0; j <= i; j++) {
                System.out.print(st);
                st = 1 - st;           // alternate karne ke liye
            }
            System.out.println();

        }
    }

    // 12th. pattern
    public static void pattern12(int n) {
        int spaces = 2 * (n - 1);
        for (int i = 1; i < n + 1; i++) {
            //numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            //spaces
            for (int k = 0; k < spaces; k++) {
                System.out.print(" ");
          }
                //numbers
                for (int l = i; l >= 1; l--) {
                    System.out.print(l);
                }
                System.out.println();
                spaces -= 2;
            }

        }


        public static void main (String[]args){
            // write your code here

//        pattern1(3);
//        pattern2(3);
//        pattern3(3);
//        pattern4(3);
//        pattern5(3);
//        pattern6(5);
//        pattern7(6);
//        pattern8(5);
//        pattern9(3);
//        pattern10(3);
//        pattern11(3);
            pattern12(3);
//        pattern13(3);
//        pattern14(3);
//        pattern15(3);
//        pattern16(3);
//        pattern17(3);
//        pattern18(3);
//        pattern19(3);
//        pattern20(3);
//        pattern21(3);
//        pattern22(3);


        }
    }



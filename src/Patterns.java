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
    public static void pattern10(int n){
        for (int i = 1; i < n+1; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int k = 1; k < n+2; k++) {
            System.out.print("*");
        }
        System.out.println();
        for (int l = 0; l < n; l++) {
            for (int m = 0; m < n-l; m++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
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
        pattern10(3);





    }
}



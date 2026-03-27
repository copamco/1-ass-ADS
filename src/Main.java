import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        Scanner sc = new Scanner(System.in);
        System.out.println("номер задачи");
        int choice = sc.nextInt();
        sc.nextLine();
        System.out.println("здраствуите введите число:");


        switch (choice) {
            case 1 -> factorialsquer(sc.nextInt(), 0 );
            case 2 -> sumarr(sc.nextInt(),0, arr);
            case 3 -> ad(sc.nextInt(),sc.nextInt(),0);
            case 4 -> {
                int n = sc.nextInt();
                revers(sc, n);
            }
            default -> System.out.println("Invalid choice");
        }
    }

    public static void factorialsquer(int n,int sum){
        if (n<1) {
            System.out.println("Output:" + sum);
            return;
        };
        factorialsquer(n-1, sum+n*n );
    }
    public static void sumarr(int n,int sum, int[] arr){
        if (n<1) {
            System.out.println("Output:" + sum);
            return;
        };
        sumarr(n-1,sum+arr[n-1],arr);
    }
    public static void ad(int a,int b,int sum){
        if (b==-1) {
            System.out.println("Output:" + sum);
            return;
        };
        ad(a,b-1, (int) (sum+Math.pow(a, b+1-1)));
    }
    public static void revers(Scanner sc, int n) {
        if (n == 0) {
            return;
        }
        int x = sc.nextInt();
        revers(sc, n - 1);
        System.out.print(x + " ");
    }
}
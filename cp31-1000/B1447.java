
import java.util.Scanner;

public class B1447 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t > 0) {

            int n = sc.nextInt();
            int m = sc.nextInt();

            int mat[][] = new int[n][m];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    mat[i][j] = sc.nextInt();
                }
            }

            int remove = Integer.MAX_VALUE;
            int sum = 0;
            int count = 0 ;

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {

                    if(mat[i][j]<0)count++;
                    sum += Math.abs(mat[i][j]);
                    remove = Math.min(remove, Math.abs(mat[i][j]));

                }
            }
            if(count%2==0)System.out.println(sum);
            else System.out.println(sum - remove - remove);

            t--;
        }
        sc.close();
    }

}

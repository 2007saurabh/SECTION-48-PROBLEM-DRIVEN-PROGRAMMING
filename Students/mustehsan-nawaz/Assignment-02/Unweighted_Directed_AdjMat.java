import java.util.Scanner;

public class Unweighted_Directed_AdjMat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int e = sc.nextInt();
        int v = sc.nextInt();

        int [][] adjMat=new int[v][v];

        for(int i=0;i<e;i++){
            int src=sc.nextInt();
            int dest=sc.nextInt();

            adjMat[src][dest]=1;
        }

        for(int i=0;i<v;i++){
            for(int j=0;j<v;j++){
                System.out.print(adjMat[i][j]+" ");
            }
            System.out.println();
        }
    }
}

import java.util.*;
public class graph_type_5{
    public static void main(String[] args){
        System.out.println("undirected weighted cyclic graph");
        System.out.println("roads between cities, weight is km (approx)");
        String[] city={"delhi","noida","ghaziabad","gurugram","faridabad"};
        int[][] km=new int[5][5];
        km[0][1]=km[1][0]=25;
        km[1][2]=km[2][1]=20;
        km[0][2]=km[2][0]=28;
        km[0][3]=km[3][0]=30;
        km[3][4]=km[4][3]=32;
        km[0][4]=km[4][0]=27;
        for(int i=0;i<5;i++){
            for(int j=i+1;j<5;j++){
                if(km[i][j]>0)System.out.println(city[i]+" - "+city[j]+" "+km[i][j]+" km");
            }
        }
        System.out.println("cycle: delhi - noida - ghaziabad - delhi");
    }
}

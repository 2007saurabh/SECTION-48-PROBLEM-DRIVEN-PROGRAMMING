import java.util.*;
public class dice_combinations_greedy{
    static long count(int left){
        if(left==0)return 1;
        long c=0;
        for(int d=1;d<=6;d++){
            if(d<=left)c+=count(left-d);
        }
        return c;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("greedy rule: always throw the biggest number that fits, min(6,left)");
        int left=n;
        int throwsUsed=0;
        while(left>0){
            if(left>=6)left-=6;
            else left=0;
            throwsUsed++;
        }
        System.out.println("greedy reached "+n+" in "+throwsUsed+" throws but it found only 1 way");
        System.out.println("so greedy is wrong for counting, see small values");
        for(int i=1;i<=10;i++){
            System.out.println("n="+i+" greedy=1 correct="+count(i));
        }
    }
}

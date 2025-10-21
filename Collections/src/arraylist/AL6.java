//unique and dublicates of array
package arraylist;
import java.util.*;
public class AL6 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++) {
            a[i]=sc.nextInt();
        }
        
        ArrayList<Integer> al1=new ArrayList<>();
        ArrayList<Integer> al2=new ArrayList<>();
        for(int i=0;i<n;i++) {
            if(!al1.contains(a[i])) {
                al1.add(a[i]);
            } else {
                if(!al2.contains(a[i])) {
                    al2.add(a[i]);
                }
            }
        }

        for(Integer x:al2) {
            System.out.print(x+" ");
        }
        System.out.println();

        for(Integer x:al1) {
            if(!al2.contains(x)) {
                System.out.print(x+" ");
            }
        }
        sc.close();
    }
}



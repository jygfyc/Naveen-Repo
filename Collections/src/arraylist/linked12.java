package arraylist;
import java.util.*;
public class linked12 {

	public static void main(String[] args) {
		int []a= {10,5,4,5,11,15,10,7,11};
		LinkedList<Integer>ll=new LinkedList<>();
		for(int i=0;i<a.length;i++) {
			int t=ll.indexOf(a[i]);
			if(t==-1) {
				ll.add(a[i]);
			}
			else {
				ll.add(t,a[i]);
			}
		}
		for(int num:ll) {
			System.out.print(num+" ");
		}

	}

}

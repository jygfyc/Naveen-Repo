//sorting method
package arraylist;
import java.util.*;
public class AL7 {

	public static void main(String[] args) {
		int[] a= {10,5,7,2,11,15,6};
		ArrayList<Integer>al=new ArrayList<>();
		for(int i=0;i<a.length;i++) {
			al.add(a[i]);
		}
		for(int i=0;i<al.size();i++) {
			for(int j=i+1;j<al.size();j++) {
				if(al.get(i)>al.get(j)) {
					int t=al.get(i);
					al.set(i, al.get(j));
					al.set(j, t);
				}
			}
		}
		System.out.print(al+" ");
		
	}

}

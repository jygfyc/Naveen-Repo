// removing multiple of 4
package arraylist;
import java.util.*;
public class AL8 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArrayList<Integer>al=new ArrayList<>();
		int n=sc.nextInt();
		for(int i=0;i<n;i++) {
			al.add(sc.nextInt());
		}
		for(int i=0;i<al.size();i++) {
			if(al.get(i)%4==0) {
				al.remove(i);
				i--;
			}
			
		}System.out.print(al);
		sc.close();
	}

}

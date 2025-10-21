package vectors123;
import java.util.*;
public class vector1233 {
	public static void main(String args[]) {
		Vector<Integer> v1=new Vector<>();
		v1.add(21);
		v1.add(33);
		v1.add(44);
		v1.add(44);
		Enumeration<Integer>e=v1.elements();
		while(e.hasMoreElements())
		{
			System.out.print(e.nextElement()+" ");
		}
		/*
		 * for(int num:v1) { System.out.print(num+" "); }
		 */
		
	}

}

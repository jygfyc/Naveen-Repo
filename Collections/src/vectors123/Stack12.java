package vectors123;
import java.util.*;
public class Stack12 {

	public static void main(String[] args) {
		Stack<Integer>s1=new Stack<>();
		s1.push(22);
		s1.push(33);
		s1.push(66);
		s1.push(55);
		
		/*
		 * for(int num:s1) { System.out.print(num+" "); }
		 */
		/*
		 * s1.pop(); System.out.print(s1);
		 */
		while(!s1.empty()) {
		System.out.print(s1.pop()+" ");
		
		}

	}

}

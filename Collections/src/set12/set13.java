package set12;
import java.util.*;
public class set13 {

	public static void main(String[] args) {
		TreeSet<Integer>tr=new TreeSet<>();
		tr.add(3);
		tr.add(44);
		tr.add(9);
		tr.add(1);
		tr.add(55);
		tr.add(2);
		System.out.println(tr);
		
		System.out.println(tr.headSet(10));
		System.out.println(tr.tailSet(10));
		
		System.out.println(tr.first());
		
		System.out.println(tr.last());
		System.out.println(tr.pollFirst());
		System.out.println(tr.pollLast());
		System.out.println(tr.higher(3));
		System.out.println(tr.lower(3));
		

	}

}

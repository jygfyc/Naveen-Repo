package arraylist;
import java.util.*;
public class AL1 {

	public static void main(String[] args) {
		ArrayList<Integer>list=new ArrayList<>();
		list.add(20);
		list.add(10);
		list.add(30);
		list.add(50);
		list.add(60);
		System.out.println("forward Direction");
		ListIterator<Integer>itr= list.listIterator();
		while(itr.hasNext()) {
			System.out.print(itr.next()+" ");
		}
		System.out.println();
		System.out.println("backword Direction");
		while(itr.hasPrevious()) {
			System.out.print(itr.previous()+" ");
		}
	}

}

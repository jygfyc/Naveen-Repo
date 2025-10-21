package arraylist;
import java.util.*;
public class AL4 {

	public static void main(String[] args) {
		ArrayList<Integer>list=new ArrayList<>();
		list.add(40);
		list.add(30);
		list.add(92);
		list.add(2);
		list.add(3);
		list.add(69);
		for(Integer num:list) {
			System.out.print(num+" ");
		}
	}

}

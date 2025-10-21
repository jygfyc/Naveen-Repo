package arraylist;
import java.util.*;
public class AL3 {
	public static void main(String args[]) {
	ArrayList<Integer>li=new ArrayList<>();
	ArrayList<Integer>li1=new ArrayList<>();
	
	for(int i=2;i<=50;i=i+2) {
		li.add(i);
	}
	for(int i=3;i<=50;i=i+3) {
		li1.add(i);
	}
	System.out.println("multiples of 2"+li);
	System.out.println("multiple of 3"+li1);
	System.out.println("common elements");
	
	for(Integer num:li1) {
		if(li.contains(num)) {
			System.out.print(num+" ");
		}
	}
}
}

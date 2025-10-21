package queue123;
import java.util.*;
public class Arrdeque {

	public static void main(String[] args) {
		ArrayDeque<String>ad=new ArrayDeque<>();
		ad.add("Bannaa");
		ad.addFirst("Kivi");
		ad.addLast("apple");
		ad.offerFirst("wef");
		ad.offerLast("ghj");
		ad.offer("tint");
		System.out.println(ad);
		System.out.println(ad.poll());
		System.out.println(ad);
		System.out.println(ad.pollFirst());
		System.out.println(ad);
		System.out.println(ad.pollLast());
		System.out.println(ad);
	}

}

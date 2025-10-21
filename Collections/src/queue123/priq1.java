package queue123;
import java.util.*;
public class priq1 {

	public static void main(String[] args) {
	PriorityQueue<Integer>pq=new PriorityQueue<>();
	pq.add(3);
	pq.offer(2);
	pq.offer(45);
	pq.add(44);
	pq.add(1);
	System.out.println(pq);
	//add-offer,add
	
	//System.out.println(pq.peek());
	//System.out.println(pq.poll());
	//System.out.println(pq.contains(44));
	//pq.clear();
	//System.out.println(pq);
	while(!pq.isEmpty()) {
		System.out.print(pq.poll()+" ");
	}
	
	//retrival-peek
	//removal-poll,remove
	}

}

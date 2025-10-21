package arraylist;
import java.util.*;;
public class AL2 {

	public static void main(String[] args) {
		ArrayList<Integer>list=new ArrayList<>();
		for(int i=1;i<=100;i++) {
			list.add(i);
		}
		
		Iterator<Integer>itr=list.iterator();
		System.out.println("printing alternatly");
		
		int a=0;
		while(itr.hasNext()) {
			int res=itr.next();
			if(a%2==0) {
				System.out.print(res+" ");
			}
			a++;
			
		}
		
		

	}

}

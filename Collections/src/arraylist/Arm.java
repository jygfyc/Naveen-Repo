package arraylist;
import java.util.*;

public class Arm {
	 int m=10;
	public static void main(String args[]) {
		 Scanner sc=new Scanner(System.in);
		 
		 try {
			 int arr[]= {1,2};
			 int p=-1;
//			String male="Uday";
//			String female="eesha";
//			String gay="Pavan";
//			String m=male+female;
//			String n=female+male;
//			if(n.equals(female+gay)) {
//				throw new NaaPillaaa("Arey Puka adhi naa pilla ra Pavan");
//			}else {
//				throw new NaaPillaaa("Hammaya Naa Pilla Safeeee............");
//			}
			 System.out.println(arr[p]);
		 }
		 catch(Exception e) {
			 System.out.print(e.getMessage());
		 }
	}

}
class NaaPillaaa extends Exception {
    public NaaPillaaa(String message) {
        super(message);
    }
}

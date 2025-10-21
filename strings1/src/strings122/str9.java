package strings122;
import java.util.*;
public class str9 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		int n=sc.nextInt();
		if(n>=0&&n<s.length()) {
			String sub=s.substring(n);
			System.out.print(sub);
		}

	}

}

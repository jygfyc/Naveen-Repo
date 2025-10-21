package strings122;
import java.util.*;
public class str7 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		char ch=sc.next().charAt(0);
		int n=s.indexOf(ch);
		boolean f=false;
		while(n!=-1) {
			System.out.print(n);
			f=true;
			n=s.indexOf(ch,n+1);
		}
	}
}

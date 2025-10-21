package strings122;
import java.util.*;
public class str4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			int a=(int)ch;
			System.out.print(ch+"   \t\t   "+a);
		}

	}

}

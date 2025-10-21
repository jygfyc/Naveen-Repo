package strings122;
import java.util.*;
public class str1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		for(int i=0;i<s.length();i+=2) {
			char ch=s.charAt(i);
			System.out.print(ch);
		}

	}

}

package strings122;
import java.util.*;
public class str3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		
		String[] word=s.split(" ");
		String l="";
		for(int i=0;i<word.length;i++) {
			if(word[i].length()>l.length()) {
				l=word[i];
			}
		}System.out.print(l);

	}

}

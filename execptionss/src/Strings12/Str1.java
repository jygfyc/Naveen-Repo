package Strings12;
import java.util.*;
class Str1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		String p=s;
		String re="";
		for(int i=s.length()-1;i>0;i--) {
			re+=s.charAt(i);
			//if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
				//c++;
			//}
			
			
			
				
			
		}if(p.equalsIgnoreCase(re)) 
				System.out.print("Palindrome");
			else {
				System.out.print("not palindrome");
			}
		

	}

}

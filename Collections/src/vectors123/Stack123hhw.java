package vectors123;
import java.util.*;
public class Stack123hhw {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		String[] s1=new String[n];
		for(int i=0;i<n;i++) {
			s1[i]=sc.next();
		}
		Stack<Integer>S1=new Stack<>();
		for(int i=0;i<n;i++) {
			String t=s1[i];
		
			if(Character.isDigit(t.charAt(0))) {
				S1.push(Integer.parseInt(t));
			}
			
			else {
				int b=S1.pop();
				int a=S1.pop();
				int res=0;
				switch(t){
					case "-":res=a-b;break;
					case "+":res=a+b;break;
					case "*":res=a*b;break;
					case "/":res=a/b;break;
					case "%":res=a%b;break;
					default:
						System.out.print("invalid"+t);
						return;
				}
				S1.push(res);
			}
		}
		System.out.print(S1.pop());
		
		sc.close();
	}
	

}

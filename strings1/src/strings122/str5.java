package strings122;
import java.util.*;
public class str5 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		char ch=sc.next().charAt(0);
		System.out.print(s.indexOf(ch));
	}
}
/*public class CharIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String s = sc.nextLine();

        System.out.println("Enter a character to find its index:");
        char ch = sc.next().charAt(0);   // Read a single character

        boolean found = false;

        System.out.println("\nCharacter '" + ch + "' found at index/indices:");
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ch) {
                System.out.println(i);   // Print index where character matches
                found = true;
            }
        }

        if (!found) {
            System.out.println("Character not found in the string.");
        }
    }
}*/
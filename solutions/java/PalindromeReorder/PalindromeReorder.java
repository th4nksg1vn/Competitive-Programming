import java.util.*;
import java.io.*;

public class PalindromeReorder{

	public static void main(String[] args) throws IOException{
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter output = new PrintWriter(new BufferedOutputStream(System.out));

		char[] word = input.readLine().trim();
		output.println(word);
		int l = word.length();
/*		
		if(l%2 == 0){
			if (word.charAt(l/2) != word.charAt(l/2 + 1)) {
				output.println("NO SOLUTION");
			}
			else{
				output.println("SOLUTION");
			}
		}
		else{
			if (word.charAt(l/2) != word.charAt(l/2 + 2)) {
				output.println("NO SOLUTION");
			}
			else{
				output.println("SOLUTION");
			}			
		}
*/
		output.flush();
	}
}
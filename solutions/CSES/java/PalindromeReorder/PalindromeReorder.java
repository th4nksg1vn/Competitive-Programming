import java.util.*;
import java.io.*;

public class PalindromeReorder{
	static BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
	static PrintWriter output = new PrintWriter(new BufferedOutputStream(System.out));

	public static void main(String[] args) throws IOException{
		String word = input.readLine().trim();
		HashMap<Character, Integer> chars = new HashMap<>();

		for(int i = 0; i < word.length(); i++){
			char thisChar = word.charAt(i);
			chars.merge(thisChar,1,Integer::sum);
		}
		int oddCount = 0;
		char oddChar = ' ';

		for (char i : chars.keySet()) {
			if((chars.get(i)%2) == 1){
				oddCount++;
				oddChar = i;
				if(oddCount > 1){
					output.println("NO SOLUTION");
					break;
				}
			}
		}

		if(oddCount<2)
			{
				StringBuilder res = new StringBuilder();
				for (char i : chars.keySet()) {
					for(int j = 0; j < chars.get(i)/2; j++)
						res.append(i);
				}
				output.println(res.toString() + (oddCount == 1 ? String.valueOf(oddChar) : "") + res.reverse().toString());
			}
			output.flush();
		}
}
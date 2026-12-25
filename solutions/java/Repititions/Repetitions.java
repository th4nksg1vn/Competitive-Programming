import java.util.*;
import java.io.*;

public class Repetitions{
	public static void main(String[] args) throws IOException{
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter output = new PrintWriter(new BufferedOutputStream(System.out));

		long n = 1, max = 1;
		String values = input.readLine().trim();
		char curr, prev;
		prev = values.charAt(0);

		for(int i = 1; i < values.length(); i++){
			curr = values.charAt(i);

			if (curr == prev){
				n++;
				if(n > max) max = n;
			}
			else
				n = 1;
			prev = curr;
		}
		output.println(max);
		output.flush();

	}
}
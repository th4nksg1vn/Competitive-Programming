import java.util.*;
import java.io.*;

public class Permutations{
	public static void main(String[] args) throws IOException{
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter output = new PrintWriter(new BufferedOutputStream(System.out));

		int n = Integer.parseInt(input.readLine().trim());
		if(n == 2 || n == 3)
			output.println("NO SOLUTION");
		else{
			StringBuilder res = new StringBuilder();
			for(int i = 2; i <= n; i+=2)
				res.append(String.valueOf(i)+" ");

			for(int i = 1; i <= n; i+=2)
				if(i==n)
					res.append(String.valueOf(i)+" ");
				else
					res.append(String.valueOf(i)+" ");
		
			output.println(res.toString());

		}
		output.flush();

	}
}
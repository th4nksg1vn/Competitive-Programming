import java.util.*;
import java.io.*;

public class TrailingZeros{

	public static void main(String[] args) throws IOException{
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter output = new PrintWriter(new BufferedOutputStream(System.out));

		int n = Integer.parseInt(input.readLine().trim());
		int res = 0;

		while (n>0){
			res += n/5;
			n /= 5;
		}

		output.println(res);
		output.flush();
	}
}
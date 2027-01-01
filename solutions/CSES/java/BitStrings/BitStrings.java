import java.util.*;
import java.io.*;

public class BitStrings{
	public static final	long limit = 1_000_000_007L;

	// Learn bit Exponentiation for this one

	public static void main(String[] args) throws IOException{
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter output = new PrintWriter(new BufferedOutputStream(System.out));
	

		int n = Integer.parseInt(input.readLine().trim());
		long res = 1L;

		for (int i = 0; i < n; i++) {
			res *= 2;
			res %= limit;
		}

		output.println(res);
		output.flush();
	}
}
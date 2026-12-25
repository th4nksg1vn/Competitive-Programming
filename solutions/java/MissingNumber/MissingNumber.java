import java.util.*;
import java.io.*;

public class MissingNumber{

	public static void main(String[] args) throws IOException{
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter output = new PrintWriter(new BufferedOutputStream(System.out));

		long start = Long.parseLong(input.readLine().trim());
		long n = (start * (start + 1)) / 2;

		StringTokenizer values = new StringTokenizer(input.readLine());

		while (values.hasMoreTokens()){
			n -= Long.parseLong(values.nextToken());
		}
		output.println(n);
		output.flush();

	}
}
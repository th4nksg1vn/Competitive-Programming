import java.util.*;
import java.io.*;

public class IncreasingArray{
	public static void main(String[] args) throws IOException{
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter output = new PrintWriter(new BufferedOutputStream(System.out));

		Long n = Long.parseLong(input.readLine().trim());
		StringTokenizer values = new StringTokenizer(input.readLine().trim());

		long curr, prev, res = 0;
		prev = Long.parseLong(values.nextToken());

		while(values.hasMoreTokens()){
			curr = Long.parseLong(values.nextToken());
			if(curr < prev)
				res += prev - curr;

			if(curr > prev)
				prev = curr;
		}

		output.println(res);
		output.flush();
	}
}
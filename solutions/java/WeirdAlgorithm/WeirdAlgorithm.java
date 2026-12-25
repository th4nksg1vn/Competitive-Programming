import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.BufferedOutputStream;
import java.io.PrintWriter;
import java.io.IOException;

public class WeirdAlgorithm{

	public static String weirdAlgorithm(long start){
		StringBuilder result = new StringBuilder(String.valueOf(start) + " ");
		long n = start;

		while(n != 1){
			if(n %2 == 0)
				n /= 2;
			else
				n = (3 * n) + 1;

			result.append(String.valueOf(n) + " ");
		}

		return (result.toString()).substring(0,result.length()-1);
	}

	public static void main(String[] args) throws IOException{
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter output = new PrintWriter(new BufferedOutputStream(System.out));

		long n = Integer.parseInt(input.readLine().trim());

		output.println(weirdAlgorithm(n));
		output.flush();
	}
}
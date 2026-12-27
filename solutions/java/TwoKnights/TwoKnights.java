import java.util.*;
import java.io.*;

public class TwoKnights{
	/**
	* Each number follows the sequence
	* k = 1: 0
	* k = 2: 6
	* (k>2):(k^2)C(2) - 4(k-2)(k-1)
	*/

	private static long nCr(int n, int r){
		if(n==r || r==0)
			return 0;

		r = Math.min(r, n-r);
		long res = 1;
		for(int i=0; i < r; i++){
			res = res * (n-i) / (i+1);
		}

		return res;
	}

	public static void main(String[] args) throws IOException{
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter output = new PrintWriter(new BufferedOutputStream(System.out));

		int n = Integer.parseInt(input.readLine().trim());
		output.println(0);

		if(n > 1)
			output.println(nCr(2*2,2));

		for(int k = 3; k <= n; k++)
			output.println(nCr(k*k,2) - 4*(k-2)*(k-1));
		
		output.flush();
	}
}
import java.util.*;
import java.io.*;

/**
 * javac CoinPiles.java;
 * for f in tests/*.in; do echo "== $f"; java CoinPiles < "$f"; done
*/

public class CoinPiles{
	static BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
	static PrintWriter output = new PrintWriter(new BufferedOutputStream(System.out));

	static void Solution(long a, long b){
		long c1 = 2*a - b;
		if((c1%3) == 0){
			c1 /= 3;
			long c2 = b - c1;
			if(c1 >= 0 && (c2%2) == 0){
				c2 /= 2;
				if(c2 >= 0){
					output.println("YES");
					return;
				}
			}
		}
		output.println("NO");
	}		


	public static void main(String[] args) throws IOException{
		int n = Integer.parseInt(input.readLine().trim());
		for (int i=0; i<n; i++) {
			long a, b;
			StringTokenizer st = new StringTokenizer(input.readLine().trim());
			a = Long.parseLong(st.nextToken());
			b = Long.parseLong(st.nextToken());
			Solution(a, b);
		}
		output.flush();
	}
}
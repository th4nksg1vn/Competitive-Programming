import java.util.*;
import java.io.*;

public class _546A{
	static BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
	static PrintWriter output = new PrintWriter(new BufferedOutputStream(System.out));

	public static void main(String[] args) throws IOException{
		int k, n, w;
		StringTokenizer st = new StringTokenizer(input.readLine().trim());
		
		k = Integer.parseInt(st.nextToken());
		n = Integer.parseInt(st.nextToken());
		w = Integer.parseInt(st.nextToken());

		int res = k * (w*(w+1)/2) - n;
		if (res < 0) res = 0;
		
		output.println(res);
		output.flush();
	}
}
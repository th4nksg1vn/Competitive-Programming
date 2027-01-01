import java.util.*;
import java.io.*;

public class NumberSpiral{

	public static long findNumber(long y, long x){
		long res = 0;
		if(y > x){
			if(y % 2 == 0)
				res = y*y - (x-1);
			else
				res = ((y-1)*(y-1)+1) + (x-1);
		}
		else{
			if(x % 2 == 1)
				res = x*x - (y-1);
			else
				res = ((x-1)*(x-1)+1) + (y-1);
		}
		return res;
	}

	public static void main(String[] args) throws IOException{
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter output = new PrintWriter(new BufferedOutputStream(System.out));

		long n = Long.parseLong(input.readLine().trim());

		for(long i=0; i<n; i++){
            StringTokenizer st = new StringTokenizer(input.readLine());
            int y = Integer.parseInt(st.nextToken());
            int x = Integer.parseInt(st.nextToken());

			output.println(findNumber(y,x));
		}
		output.flush();

	}
}
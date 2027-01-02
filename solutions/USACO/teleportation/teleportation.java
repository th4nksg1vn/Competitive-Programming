import java.util.*;
import java.io.*;

public class teleportation{

	public static void main(String[] args) throws IOException{
		BufferedReader input = new BufferedReader(new FileReader("teleport.in"));
		PrintWriter output = new PrintWriter("teleport.out");

		int a, b, x, y;
		StringTokenizer st = new StringTokenizer(input.readLine().trim());
		a = Integer.parseInt(st.nextToken());
		b = Integer.parseInt(st.nextToken());
		x = Integer.parseInt(st.nextToken());
		y = Integer.parseInt(st.nextToken());

		int res = 0;
		int noTp = Math.abs(b-a);

		int tp;
		if(Math.min(Math.abs(a-x), Math.abs(a-y)) == Math.abs(a-x))
			tp = Math.abs(a-x) + Math.abs(b-y);
		else
			tp = Math.abs(a-y) + Math.abs(b-x);

		if(noTp > tp){
			res = tp;
		}
		else{
			res = noTp;
		}
		output.println(res);
		output.flush();
	}
}
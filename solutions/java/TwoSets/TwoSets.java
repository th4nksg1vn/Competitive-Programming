import java.util.*;
import java.io.*;
 
public class TwoSets{
 
	public static void main(String[] args) throws IOException{
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter output = new PrintWriter(new BufferedOutputStream(System.out));
 
		int n = Integer.parseInt(input.readLine().trim());
		int s = n*(n+1) / 2;
 
		if(s%2 != 0)
			output.println("NO");
		else{
			output.println("YES");
			StringBuilder s1 = new StringBuilder(); StringBuilder s2 = new StringBuilder();
 
			if(n%2 == 1){ // If n is odd
				for (int i=2; i<n/2; i+=2)
					s1.append(i + " " + (n-i) +" ");
				s1.append(n);
 
				for (int i=1; i<=n/2; i+=2)
					s2.append(i + " " + (n-i)+" ");
				s2.delete(s2.length()-1, s2.length());
 
				output.println(n/2);
				output.println(s1);
				output.println(n/2 + 1);
				output.println(s2);
			}
			else{ // If n is even
				for (int i=1; i<n/2; i+=2)
					s1.append(i + " " + (n-(i-1)) +" ");
				s1.delete(s1.length()-1, s1.length());
 
				for (int i=2; i<=n/2; i+=2)
					s2.append(i + " " + (n-(i-1))+" ");
				s2.delete(s2.length()-1, s2.length());

				
				output.println(n/2);
				output.println(s1.toString());
				output.println(n/2);
				output.println(s2.toString());
			}
 
		}
		output.flush();
	}
}
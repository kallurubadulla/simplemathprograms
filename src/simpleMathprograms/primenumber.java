package simpleMathprograms;
import java.util.*;
public class primenumber {
	public static boolean isprimenumber(int n) {
		if(n<=1) {
			return false;
		}
		for(int i=2;i*i<n;i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(isprimenumber(n));
	}

}

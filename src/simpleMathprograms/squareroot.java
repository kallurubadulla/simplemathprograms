package simpleMathprograms;
import java.util.*;
public class squareroot {
	public static int findsquareroot(int n) {
		long start=1;
		long end=n;
		long ans=0;
		while(start<=end) {
			long mid=start+(end-start)/2;
			if(mid*mid==n) {
				return (int)mid;
			}
			if(mid*mid<n) {
				start=mid+1;
				 ans=mid;
			}
			else {
				end=mid-1;
			}
		}
		return (int)ans;
		
	}
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(findsquareroot(n));
	}

}

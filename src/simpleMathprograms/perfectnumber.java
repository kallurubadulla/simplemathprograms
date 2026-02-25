package simpleMathprograms;
import java.util.*;
public class perfectnumber {
	public static boolean perfectnumber(int n) {
		if(n<=1) {
			return false;
		}
		long sum=1;
		for(int i=2;i*i<n;i++) {
			if(n%i==0) {
				if(i*i!=n) {
					sum=sum+i+(n/i);
				}
				else {
					sum=sum+i;
				}
			}
		}
		return sum==(long)n;
	}
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(perfectnumber(n));
	}

}

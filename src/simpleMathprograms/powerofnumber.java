package simpleMathprograms;
import java.util.*;
public class powerofnumber {
	public static int powerofnumber(int n) {
		int rev=0;
		int original=n;
		int temp=n;
		while(temp>0) {
			int digit=temp%10;
			rev=rev*10+digit;
			temp=temp/10;
		}
		int result=(int)Math.pow(original,rev);
		return result;
	}
	public static void main (String[]args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(powerofnumber(n));
	}

}

package simpleMathprograms;
import java.util.*;
public class armstrong {
	public static boolean isarmstrong(int n) {
		int original=n;
		 int temp=n;
		 int sum=0;
		 while(temp>0) {
			 int digit=temp%10;
			 sum=sum+(digit*digit*digit);
			 temp=temp/10;
		 }
		 return sum==original;	
	}
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(isarmstrong(n));
	}

}

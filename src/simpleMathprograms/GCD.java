package simpleMathprograms;
import java.util.*;
public class GCD {
	public static int GCD(int a,int b) {
		while(b!=0){
			int reminder=a%b;
			a=b;
			b=reminder;
		}
		return a;
	}
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println(GCD(a,b));
	}

}

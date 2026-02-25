package simpleMathprograms;
import java.util.*;
public class isevenorodd {
	public static boolean iseven(int n) {
		return n%2==0;
	}
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(iseven(n));
	}

}

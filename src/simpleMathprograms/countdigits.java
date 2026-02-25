//Count Digits
//Given a positive integer n, count the number of digits in n that divide n evenly 
//(i.e., without leaving a remainder). Return the total number of such digits.
//A digit d of n divides n evenly if the remainder when n is divided by d is 0 (n % d == 0).
//Digits of n should be checked individually. If a digit is 0,
//it should be ignored because division by 0 is undefined.

package simpleMathprograms;
import java.util.*;
public class countdigits {
	public static int countdigit(int n) {
		int count=0;
		int original=n;
		int temp=n;
		while(temp>0) {
			int digit=temp%10;
			if(digit!=0 && original%digit==0) {
				count++;
			}
			temp=temp/10;
		}
		return count;
	}
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(countdigit(n));
	}

}

package simpleMathprograms;
import java.util.*;
public class lastdigitofexponent {
	public static int getlastdigit(String a,String b) {
		if(b=="0") {
			return 1;
		}
		int basedigit=a.charAt(a.length()-1)-'0';
		int lenb=b.length();
		int exponent=0;
		if(lenb==1) {
			exponent=Integer.parseInt(b)%4;
		}
		else {
			String lasttwodigit=b.substring(lenb-2);
			exponent=Integer.parseInt(lasttwodigit)%4;
			
		}
		if(exponent==0) {
			exponent=4;
		}
		int result=(int)Math.pow(basedigit,exponent);
		return result%10;
	}
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		String a=sc.nextLine();
		String b=sc.nextLine();
		System.out.println(getlastdigit(a,b));
	}

}

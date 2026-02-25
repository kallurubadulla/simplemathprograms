package simpleMathprograms;
import java.util.*;
public class divisorsofnumber {
	public static List<Integer> Printdivisors(int n){
		ArrayList<Integer>a1=new ArrayList<>();
		for(int i=1;i*i<n;i++) {
			if(n%i==0) {
				a1.add(i);
			}
			if(i!=n/i) {
				a1.add(n/i);
			}
		}
		return a1;
	}
		
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println(Printdivisors(n));
	}
	

}

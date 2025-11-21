package Numbers;
import java.util.*;
public class FibanocciSeris {
	public static void main(String[] args) {
		System.out.print("Enters number num1 and num2 : ");
		Scanner sc=new Scanner(System.in);
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		for(int i=2;i<5;i++)
		{
			int sum=num1+num2;
			System.out.print("  "+sum);
			num1= num2;
			num2=sum;
		}
	}

}

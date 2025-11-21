package Numbers;

import java.util.Scanner;

public class SUMofEVENnumbers {
  public static void main(String[] args) {
	System.out.println("Enter a min number and Max number : ");
	Scanner sc=new Scanner(System.in);
	int min=sc.nextInt();
	int max=sc.nextInt();
	int sum=0;
	for(int i=min;i<=max;i++)
	{
		if(i%2==0)
		{
			sum=sum+i;
		}
		//System.out.println(sum);
	}
	System.out.println(sum);
}
}

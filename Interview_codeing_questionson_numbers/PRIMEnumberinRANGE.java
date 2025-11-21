package Numbers;

import java.util.Scanner;

public class PRIMEnumberinRANGE {
public static void main(String[] args) {
	System.out.println("Enter min and max value numbers : ");
	Scanner sc=new Scanner(System.in);
	int min =sc.nextInt();
	int max =sc.nextInt();
	
	for(int i=min;i<=max;i++)
	{
		int count=0;
		for(int k=1;k<=i;k++)
		{
			if(i%k==0)
			{
				count=count+1;
			}
			
		}
		if(count==2)
		{
				System.out.print(i + " ");
		}
	}
	
 }
}

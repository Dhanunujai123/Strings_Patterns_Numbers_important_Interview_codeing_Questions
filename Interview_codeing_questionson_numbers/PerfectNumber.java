package Numbers;

import java.util.Scanner;

public class PerfectNumber {
	public static void main(String[] args) {
		System.out.println("Enter a Number : ");
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int sum=0;
		for(int i=1;i<num;i++)
		{
			if(num%i==0)
			{
				sum=sum+i;
			}
		}
		
		if(sum==num)
		{
			System.out.println(+num+ " is a perfect Number ");
		}
		else
		{
			System.out.println(+num+ " is not a perfecxt number ");
		}
	}

}

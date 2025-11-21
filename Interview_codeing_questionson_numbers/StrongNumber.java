package Numbers;

import java.util.Scanner;

public class StrongNumber {

	public static void main(String[] args) {
		System.out.println("Enter a Numner : ");
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		 int temp=num;
		 int sum=0;
		 
		 int r=0;
		 
		 
		 while(temp>0)
		 {
			  r=temp%10;
			  int fact=1;
			 for(int i=1;i<=r;i++)
			 {
				// int fact=1;
				 fact=fact*i;
				 //sum = sum+ fact;
			 }
			 sum = sum+ fact;
			 temp=temp/10;
			 
		 }
		 if(sum==num)
		 {
			 System.out.println(+num+ " is a StrongNumber");
		 }
		 else
		 {
			 System.out.println(+num+ " is not a StrongNumber");
		 }
	}
}

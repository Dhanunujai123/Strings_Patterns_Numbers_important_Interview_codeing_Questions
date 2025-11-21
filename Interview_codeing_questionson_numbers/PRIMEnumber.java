package Numbers;

import java.util.Scanner;

public class PRIMEnumber {
public static void main(String[] args) {
	System.out.println("Enter a number : ");
	Scanner sc=new Scanner(System.in);
	int num=sc.nextInt(); 
	int count=0;
	for(int i=1;i<=num;i++)
	{
	   if(num%i==0) 
	   {
		    count=count+1;
	   }
	}
	if(count==2)
	{
		System.out.println(+num+ " is a Prime Number ");
	}
	else
	{
		System.out.println(+num+ " is not a prime Number ");
	}
}
}

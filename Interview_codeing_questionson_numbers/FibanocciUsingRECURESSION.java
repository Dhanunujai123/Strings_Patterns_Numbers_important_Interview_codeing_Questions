package Numbers;

import java.util.Scanner;

public class FibanocciUsingRECURESSION {

	public static int fibonocci(int num)
	{
		if (num<=1)
		{  
		  return num;
		}
	    return fibonocci(num-1)+fibonocci(num-2);
	}	
	
	
	
	
	
	public static void main(String[] args)
	{
		System.out.println("Enter a number : ");
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		for(int i=0;i< num;i++)
		{
		    System.out.print(fibonocci(i) + " ");
		}
	}
}

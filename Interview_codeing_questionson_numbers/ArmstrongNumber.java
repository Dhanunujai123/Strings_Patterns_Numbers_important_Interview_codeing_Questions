package Numbers;

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String [] args )
    {
    	Scanner sc= new Scanner(System.in);
    	System.out.println("Enter a number : ");
    	//Scanner sc= new Scanner(System.in);
    	int num=sc.nextInt();
    	int r=0;
    	int temp=num;
    	int sum=0;
    	while(temp>0)
    	{
    	      r=temp% 10;
    	     sum=sum+(r*r*r);
    	     temp=temp/10;
    	     
    	}
    	if(sum==num)
    	{
    		System.out.println(+num+ "is a Armstrong Number");
    	}
    	else
    	{
    		System.out.println(+num+ "is NOT aArmstrongNumber");
    	}
    	
    	}

}

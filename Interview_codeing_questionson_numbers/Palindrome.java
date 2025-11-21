package Numbers;

import java.util.Scanner;

public class Palindrome {
 public static void main(String[] args) {
	System.out.println("Enter a number : ");
	Scanner sc=new Scanner(System.in);
	int num=sc.nextInt();
	int temp=num;
	int r;
	int rev=0;
	while(temp>0)
	{
		r=temp%10;
		rev=rev*10+r;
		temp=temp/10;
	}
	if(rev==num)
	{
		System.out.println(+ num + " is a palindrome");
	}
	else
	{
		System.out.println(+ num + " is not a palindrome");
	}
}
}

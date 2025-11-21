package Strings;

import java.util.Arrays;
import java.util.Scanner;

public class TWO_STRINGS_ANAGRAM_OR_NOT {
public static void main(String[] args) {
	 String s1;
	 String s2;
	 System.out.println("enter the string s1 and s2 : ");
	 Scanner sc=new Scanner(System.in);
	 s1=sc.next();
	 s2=sc.next();
	 s1=s1.toLowerCase();
	 s2=s2.toLowerCase();
	 
	 if(s1.length()==s2.length()) 
	 {
		 System.out.println("chance to anagram");
	 }
	 else
	 {
		 System.out.println(" not a anagram");
	 }
	 
	 
	 char[] ch1=s1.toCharArray();
	 char[] ch2=s2.toCharArray();
	 Arrays.sort(ch1);
	 Arrays.sort(ch2);
	 for(int i=0;i<ch1.length;i++)
	 {
		 if(ch1[i]!= ch2[i])
		 {
			 System.out.println("the two string " +s1+ " and "+ s2+" are not an anagram");
			 
		 }
		 break;
		
	 }
	
	 
		 System.out.println("the two string " +s1+ " and "+ s2+" are  anagram");
	 

	
	
}
}

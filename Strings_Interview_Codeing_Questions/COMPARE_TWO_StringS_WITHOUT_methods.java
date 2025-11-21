package Strings;

public class COMPARE_TWO_StringS_WITHOUT_methods {
public static void main(String[] args) {
	String s1="dhanunjai";
	String s2="Dhanunjai";
	boolean compare=false;
	s1=s1.toLowerCase();
	s2=s2.toLowerCase();
	for(int i=0;i<s1.length();i++)
	{
		if(s1.charAt(i) != s2.charAt(i))
		{
			compare=false;
			break;
		}
		else
		{
			compare=true;
		}
	}
	System.out.println("both the strings are equal =  " +compare);
	
}
}

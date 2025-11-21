package Strings;

public class To_COUNT_TOTAL_punctuation_in_STRING {
public static void main(String[] args) {
	String s="dhanun,!?";
	int count=0;
	for(int i=0;i<s.length();i++)
	{
		if(s.charAt(i)==',' || s.charAt(i)== '!' || s.charAt(i)== '?')
		{
		  
			count++;
			
		}
	}
	System.out.println(count);
}
}

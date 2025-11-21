package Strings;

public class To_COUNT_TOTAL_Characters_in_STRING {
public static void main(String[] args) {
	String s="my name is dhanunjai vamisetti";
	int count=0;
	for(int i=0;i<s.length();i++)
	{
		if(s.charAt(i) !=' ')
		{
			count++;
		}	
	}
	System.out.println("total charcters in the above string is : " +count);
}
}

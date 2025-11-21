package Strings;

import java.util.HashMap;

public class MAX_AND_MIN_CHARCTER_IN_A_STRING {
public static void main(String[] args) {
	String str="dhannunjai";
	HashMap<Character,Integer> charcount=new HashMap<>();
	for(int i=0;i<str.length();i++)
	{
		char ch=str.charAt(i);
		charcount.put(ch, charcount.getOrDefault(ch,0)+1);
		
	}
	char maxchar='\0';
	char minchar='\0';
	int maxchar_count=Integer.MIN_VALUE;
	int minchar_count=Integer.MAX_VALUE;
	for(char chh:charcount.keySet())
	{
		int count=charcount.get(chh);
		if(count>maxchar_count)
		{
			maxchar_count=count;
			maxchar=chh;
		}
		if(count <  minchar_count)
		{
			 minchar_count=count;
					 minchar=chh;
		}
	}
	System.out.println(maxchar+" : " +maxchar_count );
	System.out.println(minchar+" : " +minchar_count );
}
}

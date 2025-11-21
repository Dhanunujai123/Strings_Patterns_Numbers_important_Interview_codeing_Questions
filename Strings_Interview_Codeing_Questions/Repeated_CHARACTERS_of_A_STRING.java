package Strings;

import java.util.HashMap;

public class Repeated_CHARACTERS_of_A_STRING {
public static void main(String[] args) {
	String str="dhanunjai vamisetti";
	HashMap<Character,Integer> charactercount=new HashMap<>();
	for(int i=0;i<str.length();i++)
	{
		char ch=str.charAt(i);
		charactercount.put(ch, charactercount.getOrDefault(ch,0)+1);
		
	}
	System.out.println("the repetred charcter are : ");
	for(char key:charactercount.keySet())
	{
		if(charactercount.get(key)>1)
		{
			System.out.println(key+ " : " + charactercount.get(key));
		}
	}
}
}

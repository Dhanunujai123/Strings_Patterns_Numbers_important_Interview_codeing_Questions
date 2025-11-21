package Strings;

import java.util.HashMap;

public class CHARACTER_OCCURENCE_OF_A_STRING {
 public static void main(String[] args) {
	String str="aabbbbbc";
	HashMap<Character,Integer> map=new HashMap<>();
	for(int i=0;i<str.length();i++)
	{
		char ch=str.charAt(i);
		if(map.containsKey(ch))
		{
			int count=map.get(ch);
			count++;
			map.replace(ch, count);
			
		}
		else
		{
			map.put(ch,1);
			
		}
	}
	for(char key:map.keySet())
	{
		System.out.println(key+ " : " + map.get(key));
	}
	
}
}

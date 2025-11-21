package Strings;

import java.sql.Array;

public class STRING_TO_CHARAARRAY {
public static void main(String[] args) {
	String s="Dhanunjai";
	char[] ch=s.toCharArray();
	for(int i=0;i<s.length()-1;i++) 
	{
	   System.out.println(ch[i]+ " ");
	}
}
}

package Strings;

import java.util.Arrays;

public class SORTING_of_a_STRING {
	public static void main(String[] args) {
	
		String s="dhanunjai";
		char ch[]=s.toCharArray();
		Arrays.sort(ch);
		String str=new String(ch);
		System.out.println(str);
		
	}

}

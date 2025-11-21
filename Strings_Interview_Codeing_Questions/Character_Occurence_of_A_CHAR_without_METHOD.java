package Strings;

public class Character_Occurence_of_A_CHAR_without_METHOD {

	public static void main(String[] args) {
		int count=0; 
		String s="java is oops programming language";
		for(int i=0;i<s.length();i++)
		{
			//int count=0;
			if(s.charAt(i)=='a')
			{
				count++;
			}
		}
		System.out.println("the charcter occorence of a is : " +count);
	}
}

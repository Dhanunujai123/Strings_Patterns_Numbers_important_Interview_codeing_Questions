package Strings;

public class SUBSTRING_of_STRING {

	public static void main(String[] args) {
		String s="dhanunjai";
		for(int i=0;i<s.length();i++)
		{
			for(int j=i+1;j<s.length();j++)
			{
				System.out.println(s.substring(i,j));
			}
		}
	}
}

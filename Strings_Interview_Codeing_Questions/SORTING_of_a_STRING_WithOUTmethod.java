package Strings;

public class SORTING_of_a_STRING_WithOUTmethod {
public static void main(String[] args) {
	String s="dhanunjai";
	s=s.toLowerCase();
	char ch[]=s.toCharArray();
	for(int i=0;i<ch.length;i++)
	{
		for(int j=i+1;j<ch.length;j++)
		{
			if(ch[i]>=ch[j])
			{
				char temp=ch[i];
				ch[i]=ch[j];
				ch[j]=temp;
				
			}
		}
	}
	System.out.println(new String(ch));
}
}

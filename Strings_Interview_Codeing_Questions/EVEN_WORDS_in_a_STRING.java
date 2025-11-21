package Strings;

public class EVEN_WORDS_in_a_STRING {
public static void main(String[] args) {
	String s="dhanunjai vamisetti dhanush";
	String[] word=s.split(" ");
	
	for(String s1:word)
	{
		if(s1.length()%2==0)
		{
			System.out.println(s1);
		}
	}
	
}
}

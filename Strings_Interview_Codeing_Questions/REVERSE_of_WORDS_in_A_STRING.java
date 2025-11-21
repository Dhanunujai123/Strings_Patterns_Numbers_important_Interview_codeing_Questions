package Strings;

public class REVERSE_of_WORDS_in_A_STRING {
public static void main(String[] args) {
	String s=" a very good morning Dhanunjai";
	String reversewords[]=s.split(" ");
	for(int i=reversewords.length-1;i>=0;i--)
	{
		System.out.print(reversewords[i] + " ");
	}
}
}

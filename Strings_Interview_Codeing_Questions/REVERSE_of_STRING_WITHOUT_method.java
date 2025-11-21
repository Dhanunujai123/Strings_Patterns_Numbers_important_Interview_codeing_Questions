package Strings;

public class REVERSE_of_STRING_WITHOUT_method {
 public static void main(String[] args) {
	String s="Dhanunjai";
	String rev=" ";
	for(int i=s.length()-1;i>=0;i--)
	{
		rev=rev+s.charAt(i);
	}
	System.out.println(rev);
}
}

package Strings;

public class TO_CHECK_STRING_PALINDROMEorNOT_WITHOUT_REVERSING {
public static void main(String[] args) {
	String s="MOOM";
	int i=0;
	int j=s.length()-1;
	boolean isPalindrome=true;
	while(i<j)
	{
	        if(s.charAt(i)!=s.charAt(j))
			{
				isPalindrome=false;
				break;
			}
	        i++;
			j--;
//System.out.println("The given string is palindrome   : " +isPalindrome);
	}
	  System.out.println("The given string is palindrome   : " +isPalindrome);
  }
}

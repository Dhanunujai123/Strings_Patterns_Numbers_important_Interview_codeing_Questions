package Strings;

public class To_COUNT_VOWELS_CONSONENTS {
public static void main(String[] args) {
	String s="DhaNunjai";
	s=s.toLowerCase();
	
	int Vowelscount=0;
	int Consonentscount=0;
	int Totalcount=0;
	
	for(int i=0;i<s.length();i++)
	{
		char ch=s.charAt(i);
		if(ch== 'a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
		{
			 Vowelscount=Vowelscount+1;
		}
	}
	for(int i=0;i<s.length();i++)
	{
		char ch1=s.charAt(i);
		if(s.charAt(i) >='a' && s.charAt(i) <='z')
		{
			Totalcount++;
		}
	}
	System.out.println("Vowels count = " +Vowelscount);
	System.out.println("Total count = " +Totalcount);
	System.out.println("Consonentscount = " +(Totalcount-Vowelscount));
}
}

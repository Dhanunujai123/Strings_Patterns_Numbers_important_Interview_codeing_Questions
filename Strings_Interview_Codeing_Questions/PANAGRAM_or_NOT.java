package Strings;

public class PANAGRAM_or_NOT {
	public static void main(String[] args) {
		String s="qwertyuiopasdfghjklmnbvcxz";
		s=s.toLowerCase();
		System.out.println(isPanagram(s));
		
	}
	public static boolean isPanagram(String s)
	{
		if(s.length()<26)
		{
			return false;
		}
		for(int ch='a';ch<'z';ch++)
		{
			if(s.indexOf(ch)<0)
			{
				return false;
			}
				
		}
		return true;
	}

}

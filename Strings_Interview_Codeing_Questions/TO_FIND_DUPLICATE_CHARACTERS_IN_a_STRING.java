package Strings;

public class TO_FIND_DUPLICATE_CHARACTERS_IN_a_STRING {
public static void main(String[] args) {
	
	String s="dhanunjai vamisetti";
	char [] ch=s.toCharArray();
	int count =0;
	
	for(int i=0;i<ch.length;i++)
	{
		
		if(ch[i]==' ' || ch[i]=='0')
		{
			continue;
			
			
		}
		
		
		for(int j=i+1;j<ch.length;j++)
		{
			 
			if(ch[i]==ch[j])
			{
				count++;
				ch[j]='0';
			}
		}
		if(count>1)
		{
			System.out.println(ch[i]);
		}
		
	}
}
}

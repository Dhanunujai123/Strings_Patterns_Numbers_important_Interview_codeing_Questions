package Strings;

public class SWAP_Two_STRING_WITHOUT_temp {
  public static void main(String[] args) {
   
	String s1="dhanunjai";
    String s2="vamisetti";
    
    String str=s1+s2;
    System.out.println(str);
    int n=str.length();
    System.out.println(n);
    s1=str.substring(s2.length());
    System.out.println("String s1 = " +s1);
    s2=str.substring(0,str.length()-s2.length());
    System.out.println("String s2 = " +s2);
    
}
}

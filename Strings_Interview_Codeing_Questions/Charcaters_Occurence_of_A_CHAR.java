package Strings;

public class Charcaters_Occurence_of_A_CHAR {
 public static void main(String[] args) {
	
	 String s="java is a oops programming language";
	 int length=s.length();
	 int lenghtcount=s.replace("a","").length();
	 int charactercount=length-lenghtcount;
	 System.out.println("character occurence of char a is " +charactercount);
}
}

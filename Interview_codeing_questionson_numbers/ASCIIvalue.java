package Numbers;

import java.util.Scanner;

public class ASCIIvalue {
  public static void main(String[] args) {
	System.out.println("Enter a value : ");
	Scanner sc= new Scanner(System.in);
	char ch=sc.next().charAt(0);
	int ASCIIVALUE=ch;
	System.out.println("The ASCII value of the given char is : " +ASCIIVALUE);
	
}
}

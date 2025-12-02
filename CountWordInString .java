import java.util.Scanner;

public class CountWordInString 
{

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string");
	String str=sc.nextLine();
		
		String  words[]=str.split("\\s");
		int count=words.length;
		System.out.println("Total count of word is ");
		System.out.println(count);

	}
}
import java.util.*;
public class AsciiValue
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ASCII values with character");
		System.out.println("______________________________________________________________________________");
		for(int i=1;i<=127;i++)
		{
		System.out.println(i+"->"+(char)i);
		}
	}
}
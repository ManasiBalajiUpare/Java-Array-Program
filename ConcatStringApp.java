import java.util.*;
public class ConcatStringApp
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first string");
		String s1=sc.nextLine();
		System.out.println("ENter second string");
		String s2=sc.nextLine();
		String result=s1.concat(s2);
		System.out.println(result);
	}
}
import java.util.*;
public class ConvertToUppercase
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter string");
		String str=sc.nextLine();
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(ch>=97&&ch<=122)
			{
				ch=(char)(ch-32);
			}
			System.out.print(ch);
		}
	}
}
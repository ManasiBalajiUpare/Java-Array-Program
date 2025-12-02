import java.util.*;
public class ConvertToLowerCase
{
	public static void main(String x[])
	{
		Scanner sc= new Scanner(System.in);
		System.out.println("ENter string");
		String str=sc.nextLine();
		//String res=str.toLowerCase();
		//System.out.println(res);
	for(int i=0;i<str.length();i++)
	{
		char ch=str.charAt(i);
		if(ch>=65&&ch<=90)
		{
			ch=(char)(ch+32);
		}
		System.out.println(ch);
	}
	}

}
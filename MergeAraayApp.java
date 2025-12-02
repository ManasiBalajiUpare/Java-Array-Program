import java.util.*;
public class MergeAraayApp{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter size of first array");
		int size1=sc.nextInt();
		System.out.println("ENter size of second array");
		int size2=sc.nextInt();
		int a[]=new int[size1];
		int b[]=new int[size2];
		System.out.println("ENter first array elemnts");
		
			for(int i=0;i<a.length;i++)
			{
				a[i]=sc.nextInt();
			}
		System.out.println("ENter second  array elemnts");
		{
			for(int i=0;i<b.length;i++)
			{
				b[i]=sc.nextInt();
			}
		}
		
		int c[]=new int[size1+size2];
		int k=0;
		for(int i=0;i<c.length;i++)
		{
			if(i<a.length)
			c[k++]=a[i];
			if(i<b.length)
			c[k++]=b[i];
		}
		for(int i=0;i<c.length;i++)
		{
			System.out.print(c[i]+" ");
		}
		
		
		
	}
}
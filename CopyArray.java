import java.util.*;
public class CopyArray
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		
			System.out.println("Enter size of array");
			int size=sc.nextInt();
			int a[]=new int[size];
			int b[]=new int[size];
			System.out.println("enter element in array");
			for(int i=0;i<size;i++)
			{
				a[i]=sc.nextInt();
			}
			for(int i=0;i<size;i++)
			{
				b[i]=a[i];
			}
			System.out.println("original array");
			for(int i=0;i<size;i++)
			{
			System.out.println(a[i]+" ");
			}
			System.out.println("copied array");
			for(int i=0;i<size;i++)
			{
				System.out.println(b[i]+" ");
				
			}
			
		
	}
}
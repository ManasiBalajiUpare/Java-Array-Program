import java.util.*;
public class ArrayRotate
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter size of arrat");
		int size=sc.nextInt();
		System.out.println("Enter array Element");
		int a[]=new int[size];
		for(int i=0;i<a.length;i++)
			{
				a[i]=sc.nextInt();
			}
			System.out.println("Enter index to rotate array");
			int index=sc.nextInt();
			for(int i=0;i<=index;i++)
			{
				int first=a[0];
				for(int j=0;j<size-1;j++)
				{
					a[j]=a[j+1];
				}
				a[size-1]=first;
			}
			System.out.println("After rotate array");
			for(int i=0;i<a.length;i++)
			{
				System.out.println(a[i]+" ");
			}
	}
}
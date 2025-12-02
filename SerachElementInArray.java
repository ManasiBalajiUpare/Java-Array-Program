import java.util.*;
public  class SerachElementInArray
{
	public static void main(String x[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array");
		int size=sc.nextInt();
		int a[]=new int[size];
		System.out.println("enter the element of array");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		boolean found=false;
		System.out.println("Enter element for search in array");
		int key=sc.nextInt();
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==key)
			{
				System.out.println("element "+key+ " foun at postion"+i);
				found=true;
				break;
			}
		}
		if(!found)
		{
			System.out.println("element not found in array");
		}
	}
}
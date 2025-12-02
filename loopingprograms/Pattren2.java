public class Pattren2
{
	public static void main(String x[])
	{
		int row=6;
		for(int i=0;i<row;i++)
		{
			for(int s=i;s<row-1;s++)
			{
				System.out.print("  ");//this loop for space
			}
			for(int j=i;j>=0;j--)
			{
				System.out.print(j+" ");
			}
			for(int j=1;j<=i;j++)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
}
public class SwappingUsingCommandLine
{
	public static void main(String x[])
	{
		System.out.println("ENter two values for swapping");
		int a=Integer.parseInt(x[0]);
		int b=Integer.parseInt(x[1]);
		System.out.println("Before swappping a="+a+"b="+b);
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("After swappping a="+a+"b="+b);
	}
}
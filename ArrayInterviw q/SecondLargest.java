//Find the second largest element in an array.

public class SecondLargest
{
	public static void main(String x[])
	{
		int arr[]={10,23,56,77,22,11};
		
		int second=Integer.MIN_VALUE;
		int first=Integer.MIN_VALUE;

		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>first)
			{
				second=first;
				first=arr[i];
			}
			else if(arr[i]>second &&first!=arr[i])
			{
				second=arr[i];
			}
		}
		
		System.out.println("second largest number is:"+second);
	}
}
	
//Find all pairs of elements whose sum is equal to a given number.

public class SumAllPairs
{
	public static void main(String x[])
	{
		int arr[]={1,2,3,4,5,6,7,8};
		
		int target=10;
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]+arr[j]==target)
				{
					System.out.println(" "+arr[i]+" + "+arr[j]+"::"+target);
				}
			}
		}
	}
}
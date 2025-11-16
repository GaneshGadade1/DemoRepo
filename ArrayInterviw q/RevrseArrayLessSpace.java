public class RevrseArrayLessSpace
{
	public static void main(String x[])
	{
		int arr[]={90,10,20,30,40,50};
		
		int start=0;
		int end=arr.length-1;

		System.out.print(" without revrse::");

		for(int res:arr)
		{
			System.out.print(" "+res);
		}
		while(start<end)
		{
			int temp=arr[start];
			arr[start]=arr[end];
			arr[end]=temp;
			start++;
			end--;
		}

		System.out.print(" with revrse::");

		for(int res:arr)
		{
			System.out.print(" "+res);
		}
	}
}
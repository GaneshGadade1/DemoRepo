public class FindMax
{
	public static void main(String x[])
	{
		int arr[]={10,20,33,12,45,21,1};

		int max=arr[0];
		int min=arr[0];
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i]>max)
			{
				max=arr[i];
			}
			
			if(arr[i]<min)
			{
				min=arr[i];
			}
		}
		System.out.println("=================="+max);
		System.out.println("=================="+min);

	}
}
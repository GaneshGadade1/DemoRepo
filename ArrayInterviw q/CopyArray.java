//Copy all elements of one array into another array.

public class CopyArray
{
	public static void main(String x[])
	{
		int arr[]={10,20,30,40,50};
		int arr1[]=new int[arr.length];

		for(int i=0;i<arr.length;i++)
		{
			arr1[i]=arr[i];
		}
		
		for(int res:arr1)
		{
			System.out.println(res);
		}
	}
}
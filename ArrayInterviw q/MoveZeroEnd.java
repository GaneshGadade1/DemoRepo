//Move all zeros to the end of the array.

public class MoveZeroEnd
{
	public static void main(String x[])
	{
		int arr[]={0,10,0,0,10,20,0,30,0};
		int n=arr.length;
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]!=0)
			{
				arr[count++]=arr[i];
			}
		}
		
		//remaining with 0s

		while(count<n)
		{
			arr[count++]=0;
		}


		for(int res:arr)
		{
			System.out.print(" "+res);
		}
	}
}
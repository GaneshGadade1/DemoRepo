//Left Rotate Array by k Positions

public class LeftRotateArrayKthPosition
{
	public static void main(String x[])	
	{
		int arr[]={10,20,30,40,50,60};
		int k=2;
		int n=arr.length;

		for(int i=0;i<k;i++)	
		{
			int first=arr[0];
			
			for(int j=0;j<n-1;j++)
			{
				arr[j]=arr[j+1];
			}
			
			arr[n-1]=first;
		}


		for(int res:arr)
		{
			System.out.print(" "+res);
		}
	}
}
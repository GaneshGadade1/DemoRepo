//Right Rotate Array by k Positions

public class RightRotateArrayKthPosition
{
	public static void main(String x[])
	{
		int arr[]={10,20,30,40,50,60};
		int k=2;
		int n=arr.length;
			
		for(int i=0;i<k;i++)
		{
			int last=arr[n-1];

			for(int j=n-1;j>0;j--)
			{
				arr[j]=arr[j-1];
			}
			arr[0]=last;
		}
		
		for(int res:arr)
		{
			System.out.print(" "+res);
		}
	}
}
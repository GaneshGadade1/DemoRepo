public class RevrseArray
{
	public static void main(String x[])
	{
		int arr[]={10,20,30,40,50};
		
		int rev[]=new int[arr.length];
		int j=0;
		for(int i=arr.length-1;i>=0;i--)
		{
			rev[j]=arr[i];
			j++;
		}

		for(int res:rev)
		{
			System.out.println(res);
		}
	}
}
	
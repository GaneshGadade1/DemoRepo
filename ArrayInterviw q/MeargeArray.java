//Merge two sorted arrays into a single sorted array.

public class MeargeArray
{
	public static void main(String x[])
	{
		int arr[]={10,20,30,40,50};
		int arr1[]={60,70,80,90,100};

		int c[]=new int[arr.length+arr1.length];

		for(int i=0;i<arr.length;i++)
		{
			c[i]=arr[i];
		}

		for(int j=0;j<arr1.length;j++)
		{
			c[arr.length+j]=arr1[j];
		}
		
		for(int res:c)
		{
			System.out.print(" "+res);
		}
	}
}
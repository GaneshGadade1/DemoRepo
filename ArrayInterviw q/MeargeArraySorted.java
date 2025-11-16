//Merge two sorted arrays into a single sorted array.

public class MeargeArraySorted
{
	public static void main(String x[])
	{
		int arr[]={10,20,30,40,50};
		int n=arr.length;
		int arr1[]={60,70,80,90,100};
		int n1=arr1.length;

		int c[]=new int[n+n1];
		int i=0,j=0,k=0;

		while(i<n&&j<n1)
		{
			if(arr[i]<arr1[j])
			{
				c[k++]=arr[i++];
			}
			else
			{
				c[k++]=arr1[j++];
			}
		}
		
		while(i<n)
		{
			c[k++]=arr[i++];
		}
		while(j<n)
		{
			c[k++]=arr1[j++];
		}

		for(int res:c)
		{
			System.out.print(" "+res);
		}
	}
}

//Find intersection of two arrays.

public class IntersectionArray
{
	public static void main(String x[])
	{
		int arr1[]={10,20,30,40,50};
		int arr2[]={30,40,60,70,10,10};

		for(int i=0;i<arr1.length;i++)
		{
			boolean printed=false;
			for(int j=0;j<i;j++)
			{
				if(arr1[j]==arr1[i])
				{
					printed=true;
					break;
				}
			}
			if(printed)
			{
				continue;
			}
			
			for(int k=0;k<arr2.length;k++)
			{
				if(arr1[i]==arr2[k])
				{
					System.out.print(" "+arr1[i]);
					break;
				}
			}
		}
	}
}
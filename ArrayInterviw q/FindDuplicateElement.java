//Find duplicate elements in an array without using extra space.

public class FindDuplicateElement
{
	public static void main(String x[])
	{
		int arr[]={10,20,30,40,50,20,20,30,40,40,40,60,60};
		
		for(int i=0;i<arr.length;i++)
		{
			boolean printed=false;
			for(int j=0;j<i;j++)
			{
				if(arr[j]==arr[i])
				{
					printed=true;
					break;
				}
			}
			if(printed)
			{
				continue;
			}
				for(int k=i+1;k<arr.length;k++)
				{
					if(arr[i]==arr[k])
					{
						System.out.println(arr[i]);
						break;
					}
				}
		}
		
	}
}
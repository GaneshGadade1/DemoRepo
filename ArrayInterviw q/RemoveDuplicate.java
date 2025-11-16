//Remove duplicate elements from an array.
public class RemoveDuplicate
{
	public static void main(String x[])
	{
		int arr[]={10,20,20,30,60,80,40,40};
		
		int temp[]=new int[arr.length];
		int j=0;
		for(int i=0;i<arr.length;i++)		
		{
			Boolean isDuplicate=false;
			for(int k=0;k<j;k++)
			{
				if(arr[i]==temp[k])
				{
					isDuplicate=true;
					break;
				}
			}

			
			if(!isDuplicate)
			{
				temp[j]=arr[i];
				j++;
			}
		}

		for(int i=0;i<j;i++)
		{
			System.out.println(temp[i]);
		}
	}
}


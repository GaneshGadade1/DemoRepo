//Count frequency of each element in an array.

public class CountFrequency
{
	public static void main(String x[])
	{
		int arr[]={10,20,20,30,40,40,40,50,50,60};
		
		
		boolean visited[]=new boolean[arr.length];
		for(int i=0;i<arr.length;i++)
		{
			if(visited[i])
			{
				continue;
			}
			int count=1;
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					count++;
					visited[j]=true;
				}
			}
			
			System.out.println(arr[i]+"===="+count);
		}
		
		
	}
}
public class BinarySerach
{
	public static void main(String[] args) 
	{
		int a[]={10,20,20,30,40,40,50,60,60};
		int key=30;
		int right=a.length-1;
		int left=0;
		boolean found=false;
		
		for(int i=0;i<a.length;i++)
		{   int mid=(left+right)/2;
		    if(a[mid]==key)
		    {
		        System.out.println("found:"+mid+"---->"+key);
		        found=true;
		        break;
		    }
		    else if(a[mid]<key)
		    {
		        left=mid+1;
		    }
		    else
		    {
		        right=mid-1;
		    }
		}
		
		if(!found)
		{
		    System.out.println("not found");
		}
		
	}
}
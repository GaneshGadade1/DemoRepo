
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
public class FrequencyElement
{
	public static void main(String[] args) 
	{
		int a[]={10,20,20,30,40,40,50,60,60};
		
		HashMap<Integer,Integer>freqMap=new HashMap<Integer,Integer>();
		
		for(int i=0;i<a.length;i++)
		{
		    int key=a[i];
		    if (freqMap.containsKey(key))
		    {
		        int count=freqMap.get(key);
		        freqMap.put(key,count+1);
		    }
		    else
		    {
		        freqMap.put(key,1);
		    }
		}
		
		
		
		for(int res:freqMap.keySet())
		{
		    System.out.println(freqMap.get(res)+"-->"+res);
		}
		
		
	}
}
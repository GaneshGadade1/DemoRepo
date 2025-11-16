public class MissingNumber
{
      public static void main(String x[])
      {
         int arr[]={3,7,1,2,8,6,5};
         for(int i=0;i<arr.length;i++)
         {
              for(int j=i+1;j<arr.length;j++)
               {
                    if(arr[i]>arr[j])
                    {
                        int temp=arr[i];
                        arr[i]=arr[j];
                        arr[j]=temp;
                     }
                }
          }
          int expected=arr[0];
          for(int i=0;i<arr.length;i++)
           {
              if(arr[i]>expected)
 	     {
			System.out.println("missing is:"+expected);
			expected++;
			break;
             }
    		expected++;
           }

      }
}
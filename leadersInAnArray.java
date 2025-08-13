public class leadersInAnArray {
    public static void main(String[] args) {
        int arr[]={ 10,22,12,5,3,6};
        int n=arr.length;
        int temp[]=new int[n];
        int count=0;
        
        int leader=Integer.MIN_VALUE;
        for(int i=n-1;i>=0;i--){
            if(arr[i]>leader){
               leader=arr[i];
               temp[count]=leader;
               count++;
               
            }
        }
        for(int i=count-1;i>=0;i--){
            System.out.print(temp[i]+" ");
        }
        
        
    }
}

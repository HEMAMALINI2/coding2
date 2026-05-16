public class example{
    public static void main(String[] args) {
        int[] arr={7,8,9};
       boolean flag=true;
       int result=0;
       int n=1;
       int i=0,count=0;
      while(flag)
       { int temp=arr[0];
        for(;i<arr.length;i++){
            if(i==arr.length-1){
                arr[i]=temp;
            }
            else{
                if(i%2==0){
                    if(i==0){
                         arr[i]=arr[i+1]+1;
                         result=arr[i];
                         if(result==0){
                           i=i+1;
                           count++;
                         }
                         else{
                            arr[i]=arr[i]-1;
                         }  
                    }
                    else{
                         arr[i]=arr[i+1]+1;
                         arr[i]=arr[i]-1;
                    }
                   
                }
                else{
                    arr[i]=arr[i+1];
                    arr[i]=arr[i]-1;
                }
                
            }
        }
        if(count==arr.length){
          flag=false;}
        }
        for(int num:arr){
            System.out.println(num);
        }
    }
}
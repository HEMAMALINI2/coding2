public class PrimeEncode{
    public static void main(String[] args){
    int[] arr={10,20,30};
    int[] res=new int[arr.length];
    int n=5;
    int prime=0;
    int i=2,count=0;
    while(count<n){
        int temp=0;
        for(int j=2;j<=i;j++){
            if(i%j==0){
                temp++;
            }
        }
        if(temp<=1){
            count++;
        }
        if(count==n){
          prime=i;
        }
        i++;
    }
    
    System.out.println(prime);
    for(int k=0;k<arr.length;k++){
       res[k]=arr[k]+prime;
    }
 


    for(int num:res){
        System.out.print(num+" ");
    }
    }
}
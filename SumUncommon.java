import java.util.Arrays;
public class SumUncommon{
    public static void main(String[] args) {
        int[] arr1 = {6,7,12,70,44};
        int[] arr2 = {45,7890,123};
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        int sum=0;
        int res=0;
        for(int i=0;i<arr1.length;i++){
           boolean flag=true;
            for(int j=0;j<arr2.length;j++){
                if(arr1[i]!=arr2[j] && flag){
               sum+=arr1[i]+arr2[j];
                }
                else{
                    flag=false;
                }
            }}
        while(sum>0){
          res+=sum%10;
          sum/=10;
          if(res>9 && sum==0){
            sum=res;
            res=0;
          }
        }
        System.out.println(res);
    }
}
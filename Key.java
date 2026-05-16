public class Key{
    public static void main(String[] args) {
       int n1=3521,n2=2452,n3=1352;
       System.out.println(findKey(n1,n2,n3)); 
    }
    public static int findKey(int n1,int n2,int n3){  
       int result=0;
       int l1=Math.max(n1/1000,Math.max((n1/100)%10,Math.max((n1/10)%10,n1%10)));
       int l2=Math.max(n2/1000,Math.max((n2/100)%10,Math.max((n2/10)%10,n2%10)));
       int l3=Math.max(n3/1000,Math.max((n3/100)%10,Math.max((n3/10)%10,n3%10)));

       int s1=Math.min(n1/1000,Math.min((n1/100)%10,Math.min((n1/10)%10,n1%10)));
       int s2=Math.min(n2/1000,Math.min((n2/100)%10,Math.min((n2/10)%10,n2%10)));
       int s3=Math.min(n3/1000,Math.min((n3/100)%10,Math.min((n3/10)%10,n3%10)));

       result=(l1+l2+l3)-(s1+s2+s3);
       return result;
    }
}
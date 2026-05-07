public class FindKey{
    public static void main(String[] args){
        int n1=3521,n2=2452,n3=1352;
        String key="";
        int key0=0,key1=0,key2=0,key3=0;
        key0 = Math.max(n1/1000,Math.max(n2/1000,n3/1000)) - Math.min(n1/1000,Math.min(n2/1000,n3/1000));
        
        key1=  Math.max((n1/100)%10,Math.max((n2/100)%10,(n3/100)%10)) - Math.min((n1/100)%10,Math.min((n2/100)%10,(n3/100)%10));
        
        key2=Math.max((n1/10)%10,Math.max((n2/10)%10,(n3/10)%10)) - Math.min((n1/10)%10,Math.min((n2/10)%10,(n3/10)%10));
        
        key3 = Math.max(n1%10,Math.max(n2%10,n3%10)) - Math.min(n1%10,Math.min(n2%10,n3%10));
        
        key=key0+""+key1+""+key2+""+key3;
        System.out.println(key);
    }
}
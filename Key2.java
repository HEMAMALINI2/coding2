public class Key2{
    public static void main(String[] args) {
        int n1=3521,n2=2452,n3=1352;
        int a=(n1/100)%10;
        int b=(n2/10)%10;
        int c=Math.max((n3/1000),Math.max((n3/100)%10,Math.max((n3/10)%10,n3%10)));
        int key=a*b-c;
        System.out.println(key);
        
    }
}
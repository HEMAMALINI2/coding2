public class SplAbbreviation{
    public static void main(String[] args) {
     String n="hemamalini";
     String res="";
     if(n.length()>10){
        res+=n.charAt(0)+""+n.substring(1, n.length()-1).length()+""+n.charAt(n.length()-1);
     }
     else{
        res=n;
     }   

     System.out.println(res);
    }
}
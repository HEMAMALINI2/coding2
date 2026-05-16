public class LastVowel{
    public static void main(String[] args) {
        String[] arr={"Ate","Ace","Girl"};
        String result="";
        for(int i=0;i<arr.length;i++){
            String temp=arr[i].toLowerCase();
            if(temp.charAt(0)=='a' || temp.charAt(0)=='e' || temp.charAt(0)=='i' || temp.charAt(0)=='o'|| 
            temp.charAt(0)=='u'){
                if(temp.charAt(temp.length()-1)=='a' || temp.charAt(temp.length()-1)=='e' || 
                temp.charAt(temp.length()-1)=='i'|| temp.charAt(temp.length()-1)=='o'|| temp.charAt(temp.length()-1)=='u'){
                   result+=temp;
                }
            }
        }
        if(result.isBlank()){
            System.out.println("Matches Not Found");
        }
        else{
            System.out.println(result);
        }
    }
}
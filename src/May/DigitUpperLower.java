package May;
class Main {
    public static void main(String[] args) {
       
        String str  = "My name45 is56 Khan1265";
        String str1="";
        int count=0;
        String l="";
        String U="";
        String d="";
        for(int i=0;i<=str.length()-1;i++){
            char c=str.charAt(i);
         
             if(!Character.isWhitespace(c)){
                count++;
             }
            if(Character.isLowerCase(c)){
                l=l+c;
            }
            if(Character.isUpperCase(c)){
                U=U+c;
                }
            if(Character.isDigit(c)){
                d=d+c;
            }
            
        }
       
        System.out.println(count);
        System.out.println(l);
        System.out.println(U);
        System.out.println(d);
        
    }
}
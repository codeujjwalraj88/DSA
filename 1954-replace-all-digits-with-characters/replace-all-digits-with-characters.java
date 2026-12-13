class Solution {
    public String replaceDigits(String s) {
       String ans="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isLetter(ch)){
                ans+=ch;
            }else if(Character.isDigit(ch)){
                int currdigit=(int)ch-'0';
                int prevval=(int)s.charAt(i-1);
                int updated=prevval+currdigit;
                ans+=(char)updated;

            }
            
        }
        return ans;
    }
}
class Solution {
    public boolean isPalindrome(String s) {
        int low=0,high=s.length()-1;
        s=s.toLowerCase();
        while(low<high){
            if(!Character.isLetterOrDigit(s.charAt(low))){
                low++;
            }else if(!Character.isLetterOrDigit(s.charAt(high))){
                high--;
            }else if(s.charAt(low)!=s.charAt(high)){
                return false;
            }else{
            low++;
            high--;
            }
        }
        return true;
    }
}

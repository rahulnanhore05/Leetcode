class Solution {
    public int lengthOfLastWord(String s) {
        String trimed = s.trim();
        int length = 0;
        for (int i = trimed.length()-1; i>=0; i--){
            if (Character.isWhitespace(trimed.charAt(i))){
                return length;
            }
            length += 1;
        }
        return length;
    }
}
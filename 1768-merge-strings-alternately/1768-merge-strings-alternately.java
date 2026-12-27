class Solution {
    public String mergeAlternately(String word1, String word2) {
        int len=word1.length()+word2.length();
        char[] str=new char[len];
        int k=0;
        for(int i=0;i<len;i++){
             if (i < word1.length()) {
                str[k++] = word1.charAt(i);
            }
            if (i < word2.length()) {
                str[k++] = word2.charAt(i);
            }
        }return new String(str);
    }
}
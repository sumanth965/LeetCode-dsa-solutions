class Solution {
    public String reverseVowels(String s) {
        char str[]=s.toCharArray();
        int left=0;
        int right=str.length-1;
        String vowel="AEIOUaeiou";
        while(left<right){
            char ch=str[left];
            if (ch != 'A' && ch != 'a' &&
                ch != 'E' && ch != 'e' &&
                ch != 'I' && ch != 'i' &&
                ch != 'O' && ch != 'o' &&
                ch != 'U' && ch != 'u') 
                {
                    left++;
                }
            else if(vowel.indexOf(str[right])==-1){
                    right--;
                }
            else{
                char temp=str[left];
                str[left]=str[right];
                str[right]=temp;
                left++;
                right--;
            }
            
        }return new String(str);
    }
}
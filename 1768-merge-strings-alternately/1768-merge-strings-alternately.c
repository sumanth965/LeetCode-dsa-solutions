

char * mergeAlternately(char * word1, char * word2){
    int k=0;
    int len= strlen(word1)+strlen(word2);
    char *str=malloc(len+1);
    for(int i=0;i<len;i++){
        if(i<strlen(word1)){
            str[k++] = word1[i];

        }
        if(i<strlen(word2)){
            str[k++]=word2[i];
        }
    }
    str[k]='\0';
    return str;
}
package Graphs;

import java.util.*;

class pair{
    String word;
    int level;
    public  pair(String word,int level){
        this.word=word;
        this.level=level;
  }
}
public class WordLadder1 {
    public static void main(String[] args) {
        String beginWord = "hit", endWord = "cog";
        String[] wordlist={"hot","dot","dog","lot","log","cog"};
        int ans=wordladder(beginWord,endWord,wordlist);
        System.out.println(ans);
    }
    public static int wordladder(String beginWord, String endWord, String[] wordList){
        Queue<pair> queue=new LinkedList<>();
        queue.add(new pair(beginWord,1));
        Set<String> uniquewords=new HashSet<>();
        for(int i=0;i< wordList.length;i++){
            uniquewords.add(wordList[i]);
        }
        while(!queue.isEmpty()){
            String word=queue.peek().word;
            int l=queue.peek().level;
            queue.remove();
            if(word.equals(endWord)==true) return l;
            for(int i=0;i<word.length();i++){
                for(char ch='a';ch<='z';ch++){
                    char[] replaced=word.toCharArray();
                    replaced[i]=ch;
                    String s=new String(replaced);
                    if(uniquewords.contains(s)) {
                        uniquewords.remove(s);
                        queue.add(new pair(s,l+1));
                    }
                }
            }
        }
        return 0;
    }
}

package Graphs.Unionfind;

import java.util.*;

class pair{
    String word;
    int steps;
    public pair(String word,int steps){
        this.word=word;
        this.steps=steps;
    }
}
public class GeneticMutation {
    public static int minmutation(String startGene,String endGene,String[] bank){
        Set<String> bankset=new HashSet<>(Arrays.asList(bank));
        Set<String> visited=new HashSet<>();
        Queue<pair> queue=new LinkedList<>();
        queue.add(new pair(startGene,0));
        char[] ch={'A','C','G','T'};
        while (!queue.isEmpty()){
            pair node=queue.poll();
            String begingene= node.word;
            int step=node.steps;
            if(begingene.equals(endGene)==true) return step;
            char[] tempstring=begingene.toCharArray();
            for(int i=0;i<begingene.length();i++){
                char oldchar=tempstring[i];
                for(char c:ch){
                    if(c==oldchar) continue;
                    tempstring[i]=c;
                    String sb=new String(tempstring);
                    if(bankset.contains(sb) && !visited.contains(sb)){
                        bankset.remove(sb);
                        queue.add((new pair(sb,step+1)));
                    }
                }
                tempstring[i]=oldchar;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        String startGene="AACCGGTT", endGene = "AAACGGTA";
        String[] bank={"AACCGGTA","AACCGCTA","AAACGGTA"};
        System.out.println(minmutation(startGene,endGene,bank));
    }
}

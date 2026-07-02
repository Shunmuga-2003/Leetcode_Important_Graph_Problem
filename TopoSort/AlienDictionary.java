package Graphs.TopoSort;
import java.util.*;
public class AlienDictionary {
    public static void main(String[] args) {
        String[] words={"baa", "abcd", "abca", "cab", "cad"};
        int n= words.length;
        System.out.println(aliendictionary(words));
        List<Integer> list=new ArrayList<>();
    }
    public static String aliendictionary(String[] words){
        KhansAlgorithm kh=new KhansAlgorithm();
        Toposortbasic tp=new Toposortbasic();
        Set<Character> uniquecharacter=new HashSet<>();
        for(String s:words){
            for(char c:s.toCharArray()){
                uniquecharacter.add(c);
            }
        }
        int n=uniquecharacter.size();
        int index=0;
        HashMap<Character,Integer> chartoint=new HashMap<>();
        HashMap<Integer,Character> inttochar=new HashMap<>();
        for(char c:uniquecharacter){
            chartoint.put(c,index);
            inttochar.put(index,c);
            index++;
        }
        ArrayList<ArrayList<Integer>> adjlist=new ArrayList<>();
        for(int i=0;i<n;i++){
            adjlist.add(new ArrayList<>());
        }
        for(int i=0;i< words.length-1;i++){
            String s1=words[i];
            String s2=words[i+1];
            int len=Math.min(s1.length(),s2.length());
            for(int j=0;j<len;j++){
                if(s1.charAt(j)!= s2.charAt(j)){
                    int u = chartoint.get(s1.charAt(j));
                    int v = chartoint.get(s2.charAt(j));
                    adjlist.get(u).add(v);
                    break;
                }
            }
        }
        List<Integer> ans=Toposortbasic.toposort(n,n-1,adjlist);
                String s="";
        for(int topo:ans){
            s+=inttochar.get(topo);
        }
        return s;

    }
}
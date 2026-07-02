package Graphs.Unionfind;

import java.util.*;

public class AccountsMerge {

    public static void main(String[] args) {
        List<List<String>> accounts = new ArrayList<>();

        accounts.add(Arrays.asList("John","johnsmith@mail.com","john_newyork@mail.com"));
        accounts.add(Arrays.asList("John","johnsmith@mail.com","john00@mail.com"));
        accounts.add(Arrays.asList("Mary","mary@mail.com"));
        accounts.add(Arrays.asList("John","johnnybravo@mail.com"));

        // Print the list
        for (List<String> acc : accounts) {
            System.out.println(acc);
        }
        System.out.println();

        for (List<String> acc : accountsMerge(accounts)) {
            System.out.println(acc);
        }
    }
    public static List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        DisjointSetbysize ds = new DisjointSetbysize(n);
        HashMap<String, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < accounts.get(i).size(); j++) {
                String mail = accounts.get(i).get(j);
                if (map.containsKey(mail) == false) {
                    map.put(mail, i);
                } else {
                    ds.unionBySize(i, map.get(mail));
                }
            }
        }
        ArrayList<String>[] mergedmail = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            mergedmail[i] = new ArrayList<>();
        }
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            String mail = entry.getKey();
            int id = ds.findparent(entry.getValue());
            mergedmail[id].add(mail);
        }
        List<List<String>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (mergedmail[i].size() == 0) continue;
            Collections.sort(mergedmail[i]);
            List<String> temp =new ArrayList<>();
            temp = new ArrayList<>();
            temp.add(accounts.get(i).get(0));
            for (String it : mergedmail[i]) {
                temp.add(it);
            }
            ans.add(temp);
        }
        return ans;
    }
}
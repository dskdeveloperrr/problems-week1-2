import java.util.*;

class TrieNode {
    Map<Character,TrieNode> children=new HashMap<>();
    int freq=0;
    boolean end=false;
}

public class problem7 {

    static TrieNode root=new TrieNode();
    static Map<String,Integer> frequency=new HashMap<>();

    static void insert(String word){

        TrieNode node=root;

        for(char c:word.toCharArray())
            node=node.children.computeIfAbsent(c,k->new TrieNode());

        node.end=true;

        frequency.put(word,frequency.getOrDefault(word,0)+1);
    }

    static void dfs(TrieNode node,String prefix,List<String> result){

        if(node.end) result.add(prefix);

        for(char c:node.children.keySet())
            dfs(node.children.get(c),prefix+c,result);
    }

    static List<String> search(String prefix){

        TrieNode node=root;

        for(char c:prefix.toCharArray()){
            if(!node.children.containsKey(c))
                return new ArrayList<>();
            node=node.children.get(c);
        }

        List<String> list=new ArrayList<>();
        dfs(node,prefix,list);

        list.sort((a,b)->frequency.get(b)-frequency.get(a));

        return list.subList(0,Math.min(10,list.size()));
    }

    public static void main(String[] args){

        insert("java tutorial");
        insert("javascript");
        insert("java download");

        System.out.println(search("jav"));
    }
}
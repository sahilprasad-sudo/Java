import java.util.*;

class TrieNode{
    Map<Character,TrieNode>children = new HashMap<>();
    boolean end;
    int count;
}
public class longestCommonPrefix{
    public static void main(String args[]){

    }
    void insert(TrieNode root,String w){
        TrieNode curr = root;
        for(int i=0;i<w.length();i++){
            char ch = w.charAt(i);
            if(!curr.children.containsKey(ch)){
                curr.children.put(ch,new TrieNode());
            }
            curr = curr.children.get(ch);
                curr.count++;
        }
        curr.end = true;
    }
}
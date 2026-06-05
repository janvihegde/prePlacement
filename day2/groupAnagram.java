import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Arrays;


public class groupAnagram {
    public static void main(String[] args) {
        String[] inp = {"eat","bat","tan","nat","ate","ant"};
        Hashtable<String,ArrayList> tab = new Hashtable<>();
        for(String each:inp){
            char[] temp=each.toCharArray();
            Arrays.sort(temp);
            String key=new String(temp);
            tab.putIfAbsent(key,new ArrayList<>());
            tab.get(key).add(each);
        }
        System.out.println(tab.values());

    }
}

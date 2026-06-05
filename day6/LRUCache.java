package day6;

import java.util.Deque;
import java.util.Hashtable;
import java.util.LinkedList;

public class LRUCache {
    private int size;
    private Deque<Integer> deq=new LinkedList<>();
    private Hashtable<Integer,Integer> tab=new Hashtable<>();
    public LRUCache(int cap){
        this.size=cap;
    }
    public void put(int key,int value){
        if(tab.containsKey(key)){
            deq.remove(key);
            tab.put(key,value);
            deq.offerFirst(key);
            System.out.println(tab);
            return;
        }
        if(deq.size()==size){
            int exists=deq.pollLast();
            tab.remove(exists);
            System.out.println("LRU key was "+exists+" ,evicts key...  ");
        }
        tab.put(key, value  );
        deq.offerFirst(key);
        System.out.println(tab);

    }
    public int get(int key){
        if(tab.containsKey(key)){
            deq.remove(key);
            deq.offerFirst(key);
            return tab.get(key);
        }else return -1;
    }
    public static void main(String[] args) {
        
    }
}

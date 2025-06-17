package Iterators;

import java.util.*;

public class IteratorPractice
{
    public static void main(String[] args) {
        //iterator for a list
        List<String>list=List.of("apple","cat","banana","elephant");
        Iterator<String> listIter=list.iterator();
        while(listIter.hasNext())
        {
            String element=listIter.next();
//            listIter.remove();if this line is uncommented we get an Unsupported Exception because List.of() returns an immutable list !
            System.out.println(element);
        }
        System.out.println("list -> "+list);
        //iterator for a map
        Map<String,Integer>map=new HashMap<>();
        map.put("one",1);
        map.put("two",2);
        map.put("three",3);
        map.put("four",4);
        Iterator<String>mapIter=map.keySet().iterator();
        while(mapIter.hasNext())
        {
            String key=mapIter.next();
//            mapIter.remove();if uncommented the map finally becomes empty
            System.out.println("key -> "+key+" map -> "+map.get(key));
        }
        System.out.println("map -> "+map);
        //remember that we can only remove the key that was last accessed by the iterator !
    }
}
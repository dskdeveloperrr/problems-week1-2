import java.util.*;

public class problem5 {

    static Map<String,Integer> pageViews = new HashMap<>();
    static Map<String,Set<String>> uniqueUsers = new HashMap<>();
    static Map<String,Integer> sourceCount = new HashMap<>();

    static void processEvent(String url, String user, String source){

        pageViews.put(url,pageViews.getOrDefault(url,0)+1);

        uniqueUsers.computeIfAbsent(url,k->new HashSet<>()).add(user);

        sourceCount.put(source,sourceCount.getOrDefault(source,0)+1);
    }

    static void dashboard(){

        System.out.println("Top Pages:");

        pageViews.entrySet()
                .stream()
                .sorted((a,b)->b.getValue()-a.getValue())
                .limit(10)
                .forEach(e-> System.out.println(
                        e.getKey()+" "+e.getValue()+" views ("+
                                uniqueUsers.get(e.getKey()).size()+" unique)"
                ));

        System.out.println("Sources:"+sourceCount);
    }

    public static void main(String[] args){

        processEvent("/news","user1","google");
        processEvent("/news","user2","facebook");
        processEvent("/sports","user3","google");

        dashboard();
    }
}
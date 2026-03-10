import java.util.*;

class TokenBucket {

    int tokens;
    int max;
    long lastRefill;

    TokenBucket(int max){
        this.max=max;
        this.tokens=max;
        this.lastRefill=System.currentTimeMillis();
    }

    synchronized boolean allow(){

        long now=System.currentTimeMillis();

        if(now-lastRefill>3600000){
            tokens=max;
            lastRefill=now;
        }

        if(tokens>0){
            tokens--;
            return true;
        }

        return false;
    }
}

public class problem6 {

    static Map<String,TokenBucket> clients=new HashMap<>();

    static boolean check(String id){

        clients.putIfAbsent(id,new TokenBucket(1000));

        return clients.get(id).allow();
    }

    public static void main(String[] args){

        System.out.println(check("abc123"));
        System.out.println(check("abc123"));
    }
}

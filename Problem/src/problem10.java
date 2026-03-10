import java.util.*;

public class problem10 {

    static int L1_SIZE = 3;

    static LinkedHashMap<String, String> L1 =
            new LinkedHashMap<>(16,0.75f,true){
                protected boolean removeEldestEntry(Map.Entry e){
                    return size()>L1_SIZE;
                }
            };

    static Map<String,String> L2 = new HashMap<>();

    static Map<String,String> L3 = new HashMap<>();

    static {
        L3.put("video1","DB_DATA1");
        L3.put("video2","DB_DATA2");
        L3.put("video3","DB_DATA3");
    }

    static String getVideo(String id){

        if(L1.containsKey(id)){
            System.out.println("L1 HIT");
            return L1.get(id);
        }

        if(L2.containsKey(id)){
            System.out.println("L2 HIT");
            String data=L2.get(id);
            L1.put(id,data);
            return data;
        }

        if(L3.containsKey(id)){
            System.out.println("L3 HIT");
            String data=L3.get(id);
            L2.put(id,data);
            return data;
        }

        return null;
    }

    public static void main(String[] args){

        System.out.println(getVideo("video1"));
        System.out.println(getVideo("video1"));
        System.out.println(getVideo("video2"));
    }
}

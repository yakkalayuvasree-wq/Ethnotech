import java.util.*;
import java.util.HashMap;

class hashMap
{
    public static void main(String[]args)
    {
        HashMap<String, String> Livingbeing = new HashMap<>();
        Livingbeing.put("Tree1", "NeemTree");
        Livingbeing.put("Tree2", "BananaTree");
        Livingbeing.put("Tree3", "ManagoTree");
        Livingbeing.put("Animal","Lion");
        System.out.println(Livingbeing);

        System.out.println("Animal: " + Livingbeing.get("Animal"));

        Livingbeing.remove("Tree2");
        System.out.println("After removing Tree2: " + Livingbeing);

        System.out.println("Contains key 'Animal'? "+ Livingbeing.containsKey("Animal"));
        System.out.println("Contains value 'Lion'? "+ Livingbeing.containsValue("Lion"));

    }
}
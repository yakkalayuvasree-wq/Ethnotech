import java.util.*;
import java.util.LinkedHashMap;

class Numbers
{
    public static void main(String[]args)
    {
        LinkedHashMap<String, Integer>Numbers = new LinkedHashMap<>();
        Numbers.put("Mahi", 1);
        Numbers.put("Sree", 2);
        Numbers.put("Guru", 3);

        System.out.println(Numbers);
        for(Integer num : Numbers.values())
        {
            if(num % 2 == 0)
            {
                System.out.println(num);
            }
        }
    }
}
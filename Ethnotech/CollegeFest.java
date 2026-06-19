import java.util.*;
import java.util.LinkedList;
class collegeFest
{
    public static void main(String[]args)
    {
       Queue<String>queue = new LinkedList<>();
       
       queue.add("Manu");
       queue.add("Mahi");
       queue.add("Sree");
       queue.add("Karthik");
       queue.add("Sree");
       queue.add("Murali");
       
       System.out.println("Original Registrations:");
       System.out.println(queue);
       queue.remove();

        Queue<String> uniqueQueue = new LinkedList<>();
        HashSet<String> set = new HashSet<>();

        while(!queue.isEmpty())
        {
            String student = queue.remove();

            if(set.add(student))
            {
                uniqueQueue.add(student);
            }
        }
        System.out.println("Unique Registrations:");
        System.out.println(uniqueQueue);
    }
}
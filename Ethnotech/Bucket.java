package CollectionExample;
import java.util.HashMap;

class Bucketdemo
{
    public static void main(String[]args)
    {
        HashMap<String, Integer>mailbox = new HashMap<>();
        mailbox.put("Sree", 12);
        mailbox.put("Mahi", 18);
        mailbox.put("Karthik", 26);
        mailbox.put("Murali", 32);
        System.out.println(mailbox);
    }
}
package CollectionExample;
import java.util.*;
import java.util.Hashset;
import java.util.set;

public class ExampleCollection
{
   public static void main(String[]args)
   {
    System.out.println("Set Program + HashSet, TreeSet,Linked LIst");
    Set<Integer> Rolln0 = new HashSet<>();
    Rollno.add(1);
    Rollno.add(2);
    Rollno.add(3);
    System.out.println("This is for Set");
    System.out.println("Printed Set Roll Numbers : " + Rollno);

    System.out.println("=============HashSet==============");

    HashSet<Integer> numbers = new HashSets<>();
    numbers.add(101);
    numbers.add(102);
    numbers.add(103);
    numbers.add(104);
    System.out.println("HashSet is for maintaing ordered List");
    System.out.println("Find the number :"+ numbers.contains(101));
    System.out.println("Remove the numbers : " + numbers.remove(103));
    System.out.println("Printed HashSet numbers : "+numbers);

    LinkedHashSet<Integer> num = new LinkedHashSet<>();
    for(Integer i : numbers)
    {
        num.add(i);
    }
    System.out.println("Size of the Student NUmbers :" +num.size());
    System.out.println("To check it is empty"+num.isEmpty());
    System.out.println("Check for contains"+num.contains(102));

    System.out.println("======TreeSet=======");

    Set<String> treeset = new TreeSet<>();
    for(String roll : students)
    {
        treeset.add(roll);
    }

        System.out.println("TreeSet stores elements in sorted order");
        System.out.println("TreeSet Elements: " + tree);
        System.out.println("First Element: " + tree.first());
        System.out.println("Last Element: " + tree.last());
        System.out.println("Higher than 20: " + tree.higher(20));
        System.out.println("Lower than 20: " + tree.lower(20));
   }
}
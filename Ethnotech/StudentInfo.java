import java.util.Scanner;
class StudentInfo
{
    public static void main(String[]args)
    {
        ArrayList<String> students = new ArrayList<>();

        students.add("Mahi");
        students.add("Sree");
        students.add("Karthik");
        students.add("Guru");
        students.add("Mounika");

        System.out.println("Student List: " + students);

        students.remove("Mounika");

        System.out.println("After Removing: " + students);

        students.add("Murali");

        System.out.println("After Adding: " + students);
    }
}
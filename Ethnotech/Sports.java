class Sportsman 
{
    String name;
    int age;
    String sport;
    String country;

    void train() 
    {
        System.out.println(name + " is training.");
    }

    void playMatch() 
    {
        System.out.println(name + " is playing a match.");
    }

    void displayDetails() 
    {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Sport: " + sport);
        System.out.println("Country: " + country);
    }

    public static void main(String[] args) 
    {
        Sportsman s1 = new Sportsman();

        s1.name = "Mahi";
        s1.age = 22;
        s1.sport = "Cricket";
        s1.country = "India";

        s1.displayDetails();
        s1.train();
        s1.playMatch();
    }
}
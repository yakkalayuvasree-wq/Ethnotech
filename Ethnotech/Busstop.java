class Busstop 
{
    String stopName;
    Busstop next;

    Busstop(String stopName) 
    {
        this.stopName = stopName;
        this.next = null;
    }
}
class Busroot 
{
    public static void main(String[] args) 
    {

        Busstop first = new Busstop("Madanapalli");
        Busstop second = new Busstop("Viswam");
        Busstop third = new Busstop("MITS");

        first.next = second;
        second.next = third;

        Busstop temp = first;

        while (temp != null) 
        {
            System.out.print(temp.stopName + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}
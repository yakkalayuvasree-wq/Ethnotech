class Mythread extends Thread 
{
        //overriding from main class thread
        @Override
        public void run()
        {
          System.out.println("Thread is Started");
        }   
}
public class ThreadDemo
{
    public static void main(String[]args)
    {
        //creation of the thread
        Thread t1 = new Thread(new Mythread());
        //start invoking
        t1.start();
    }
}
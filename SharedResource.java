package Day7;

public class SharedResource
{
    private int value = 0;
    private boolean available = false;

    public synchronized void produce(int value)
    {
        try
        {
            while(available)
            {
                wait();
            }

            this.value = value;

            System.out.println(
                    "Produced : " + value);

            available = true;

            notify();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }

    public synchronized void consume()
    {
        try
        {
            while(!available)
            {
                wait();
            }

            System.out.println(
                    "Consumed : " + value);

            available = false;

            notify();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
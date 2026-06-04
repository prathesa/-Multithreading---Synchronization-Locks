package Day7;

public class Main
{
    public static void main(String[] args)
    {
        SharedResource resource =
                new SharedResource();

        Thread producer =
                new Thread(
                        new Runnable()
                        {
                            public void run()
                            {
                                for(int i = 1;
                                    i <= 10;
                                    i++)
                                {
                                    resource.produce(i);

                                    try
                                    {
                                        Thread.sleep(500);
                                    }
                                    catch(Exception e)
                                    {
                                        System.out.println(e);
                                    }
                                }
                            }
                        });

        Thread consumer =
                new Thread(
                        new Runnable()
                        {
                            public void run()
                            {
                                for(int i = 1;
                                    i <= 10;
                                    i++)
                                {
                                    resource.consume();

                                    try
                                    {
                                        Thread.sleep(700);
                                    }
                                    catch(Exception e)
                                    {
                                        System.out.println(e);
                                    }
                                }
                            }
                        });

        producer.start();
        consumer.start();

        try
        {
            producer.join();
            consumer.join();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        System.out.println(
                "\nAll tasks completed successfully.");
    }
}
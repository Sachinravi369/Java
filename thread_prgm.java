public class thread_prgm implements Runnable{
    Thread t1,t2;
    int i;
    thread_prgm()
    {
        t1=new Thread(this);
        t2=new Thread(this);
        t1.start();
        t2.start();
    }
    public void run()
    {
        try{
            for (i=0;i<5;i++)
            {
                if(Thread.currentThread()==t1)
                {
                    System.out.println("First Thread:t1");
                    //t1.sleep(100);
                }
                else
                {
                    System.out.println("Second Thread:t2");
                    //t2.sleep(100);
                }
                 
            }
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
    public static void main(String args[])
    {
        new thread_prgm();
    }
}

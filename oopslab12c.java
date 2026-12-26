class MyThread implements Runnable
{
    public void run()
    {
        for(int i = 1; i <= 5; i++)
        {
            System.out.println("Child Thread: " + i);
        }
    }
}

class oopslab12c
{
    public static void main(String args[])
    {
        MyThread obj = new MyThread();
        Thread t = new Thread(obj);
        t.start();

        for(int i = 1; i <= 5; i++)
        {
            System.out.println("Main Thread: " + i);
        }
    }
}
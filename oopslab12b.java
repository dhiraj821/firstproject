class oopslab12b
{
    public static void main(String args[])
    {
        Thread t = Thread.currentThread();

        System.out.println("Current Thread: " + t);

        for(int i = 1; i <= 5; i++)
        {
            System.out.println("Main Thread: " + i);
        }
    }
}
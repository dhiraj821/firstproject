
import java.util.Scanner;
public class calc{
    public static void main(String[]args){
Scanner sc=new Scanner(System.in);
System.out.println("n:enter type of cal /n ");
int n=sc.nextInt();
int a=sc.nextInt();
int b=sc.nextInt();
switch(n){

    case 1:{
        System.out.println(a+b);
        break;
    }
    case 2:{
        System.out.println(a-b);
        break;
    }
    case 3:{
        System.out.println(a*b);
        break;
    }
    case 4:{
        System.out.println(a%b);
        break;
    }
}
    }
}

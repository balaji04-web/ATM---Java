import java.io.*;
import java.util.*;
import java.lang.*;
public class ATM
{
   int bal=2500,user=0,input=0;
    Scanner sc=new Scanner(System.in);
    int add()
    {
        System.out.println("Enter the values");
        user=sc.nextInt();
        bal+=user;
        System.out.println("Amount creadited Successfully\n");
        return 0;
    }
    int sub()
    {
        System.out.println("Enter the values");
        user=sc.nextInt();
        if(bal<user)
        {
            System.out.println("Your account is in underflow of cash\n");
        }
        else
        {
        bal-=user;
        System.out.println("Amount Debited Successfully\n");
        }
      return 0;  
    }
    void show()
    {
        System.out.println("Balance amount in the bank = "+bal+"\n");
    }
    void display()
    {
        while(input!=4)
        {
            System.out.println("Choose the option:-\n 1=Add amount\n 2=cash withdraw\n 3=view the account balance\n 4= to exit the program");
        input=sc.nextInt();
        if(input==1)
        {
        add();
        }
            else if(input==2)
            {
                sub();
            }
            else if(input==3)
            {
                show();
            }
            else if(input==4)
            {
                System.out.println("Thanks.....\n");
            break;
            }
            else
            {
                System.out.println("Choose correctly....error!!!");
            }
    }
    }
    public static void main(String args[])
    {
        int check,count=1,pin=2720;
        ATM a=new ATM();
        Scanner sc=new Scanner(System.in);
        while(true)
        {
        System.out.println("Enter The Pin Number : ");
        check=sc.nextInt();
        if(check==pin)
        {
            System.out.println("Welcome Back Balaji....!!!\n");
            a.display();
        }
        else if(count==3)
        {
            System.out.println("Error!!! Wrong pin try again with correct pin after 24hrs");
        break;
        }
        else
            {
                System.out.println("Error!!! Wrong pin\n");
                count++;
            }
        }
    }
}
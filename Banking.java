import java.util.*;

class Account
{
  int accnumber;
  double balance;

  Account()
  {
    accnumber = 0;
    balance = 0;
  }

  Account(int accnumber, double balance)
  {
      this.accnumber = accnumber;
      this.balance = balance;
  }
}

class  SBAccount extends Account
{
   SBAccount()
   {
      super();
   } 

   SBAccount(int accnumber,double balance)
   {
         super(accnumber,balance);
         System.out.println("New SBAccount opened with this credentials ");
         System.out.println("Account number : " + accnumber);
         System.out.println("Balance : " + balance);
   }

   void deposit(double amount)
   {
 
       if(amount>0)
       {
           System.out.println("Current Balance : " + balance);
           System.out.println("Deposit Amount : " + amount);
           balance+=amount;
           System.out.println("balance after amount deposited : " + balance);
       }

       else
       System.out.println("Invalid amount");
   }

   void withdraw(double amount)
   {
       if(balance-amount>1000)
       {
           System.out.println("Current Balance : " + balance);
           System.out.println("Withdraw Amount : " + amount);
           balance-=amount;
           System.out.println("Balance amount after withdraw : " + balance);
       }

       else
       System.out.println("Insufficient Balance");
   }

   void calc_interest()
   {
       double intrest = balance * 4/100;
       System.out.println("Current Balance : " + balance);
       System.out.println("Intrest : " + intrest);
       balance+=intrest;
       System.out.println("Available Balance  after interest: " + balance);
   }
}

class FDAccount extends Account
{
 int period;
 FDAccount()
 {
     super();
 }

 FDAccount(int accnumber,double balance,int period)
 {
    super(accnumber,balance);
    this.period = period;
    System.out.println("New FD account opened with following credentials : ");

    System.out.println("Account number : " + accnumber);
    System.out.println("Balance : " + balance);
    System.out.println("Period  : " + period);
 }

 double calc_interest()
 {
     double intrest = balance * 8.25 * period / (12*100);
     balance+=intrest;
     return balance;
}

void close()
{
   System.out.println("Amount deposited : " + balance);
   System.out.println("Period : " + period);
   balance +=calc_interest();
   System.out.println("Maturity Amount : " + balance);
}
}

class Customer
{
    int cust_id;
    String name,address;
    SBAccount sb;
    FDAccount fd;
    static int sbaccno = 1234;
    static int fdaccno = 6789;

    Scanner sc = new Scanner(System.in);
    Customer()
    {
        cust_id = 0;
        name = null;
        address = null;
    }

    Customer(int cust_id,String name,String address)
    {
        this.cust_id = cust_id;
        this.name = name;
        this.address = address;
     }

    void createAccount(int type)
    {
        double amount;
        int period;
        
        if(type==1)
        {
            System.out.println("Enter the initial amount to open a new SB Account : ");

            amount = sc.nextDouble();
            sb = new SBAccount(sbaccno++,amount);
        }

        else if(type==2)
        {
             System.out.println("Enter deposit amount & period to open a new FD Account : ");

             amount = sc.nextDouble();
             period = sc.nextInt();
             fd = new FDAccount(fdaccno++,amount,period);
        }

        else
        System.out.println("Invalid choice");
    }

    void transaction(int type)
   {
          double amount;
          if(type==1)
          {
             System.out.println("Enter amount to deposit in SBAccount : ");
             amount = sc.nextDouble();
             sb.deposit(amount);
           }

          else if(type==2)
          {
             System.out.println("Enter amount to withdraw in SBAccount : " );
             amount = sc.nextDouble();
             sb.withdraw(amount);
          }

          else if(type==3)
          sb.calc_interest();

          else if(type==4)
          fd.close();
          
          else
          System.out.println("Invalid Choice");
     }
          
}
   
     
class BankDemo
{
     public static void main(String arg[])
   {
          Customer c[] = new Customer[5];
          int ch1,ch2,ch3,custid;
          String name,address;
          Scanner sc = new Scanner(System.in);

          int i = 0;
          do
          {
              System.out.println("SL-Bank");
              System.out.println("Main Menu");
              System.out.println("SB-Account ---->1");
              System.out.println("FD-Account ---->2");
              System.out.println("Exit!---->3");
              System.out.println("Enter your choice ?: ");

              ch1 = sc.nextInt();

              switch(ch1)
              {
                    case 1:
                        do{
                        System.out.println("--------------------");
                        System.out.println("----SB-Account------");
                        System.out.println("Create-Account---->1");
                        System.out.println("Deposit---->2");
                        System.out.println("Withdraw---->3");
                        System.out.println("Calculate_intrest---->4");
                        System.out.println("Exit!---->5");

                        System.out.println("Enter your choice ?: ");
                        ch2 = sc.nextInt();

                        switch(ch2)
                        {
                            case 1:
                               System.out.println("Enter your Name & address: ");
                               name = sc.nextLine();
                               address = sc.nextLine();
                               c[i] = new Customer(i,name,address);
                               c[i].createAccount(1);
                               i++;
                               break;
                            case 2:
                                  System.out.println("Enter customer-id : ");
                              
                                  custid = sc.nextInt();;
                                  c[custid].transaction(1);
                                  break;
                         
                            case 3:
                                  System.out.println("Enter customer-id : ");
                                   custid = sc.nextInt();
                                   c[custid].transaction(2);
                                   break;

                            case 4:
                                  System.out.println("Enter customer-id : ");
                                   custid = sc.nextInt();
                                   c[custid].transaction(3);
                                   break;
                            case 5:
                                System.out.println("Exiting");
                                break;
                            
                            default:
                                System.out.println("Invaliud choice");
                       }
                       }while(ch2!=5);
                       break;
              case 2:
                    do{
                             System.out.println("--------------------");
                             System.out.println("----FD-Account------");
                             System.out.println("Create-Account---->1");
                             System.out.println("Close---->2");
                             System.out.println("Exit---->3");
                             System.out.println("Enter your choice? : ");
                             ch3 = sc.nextInt();
                             
                              switch(ch3)
                               {
                                  case 1:
                                     System.out.println("Enter your Name & address: ");
                                     name = sc.nextLine();
                                     address = sc.nextLine();
                                     c[i] = new Customer(i,name,address);
                                     c[i].createAccount(2);
                                     i++;
                                     break;
                                 
                                 case 2:
                                    System.out.println("Enter Customer id : ");
                                    custid = sc.nextInt();
                                    c[custid].transaction(4);
                                    break;

                                 case 3:
                                      System.out.println("Exiting");
                                      break;

                                default:
                                     System.out.println("Invalid choice");

                               } 
                     }while(ch3!=3);
                     break;
             case 3:
                System.out.println("Exiting");
                break;

           default:
                System.out.println("Invalid choice");
}
}while(ch1!=3);

}
}
                                
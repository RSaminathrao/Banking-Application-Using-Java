import java.util.*;
class Account
{
	protected int accnumber;
	protected double balance;

	Account()
	{
		accnumber=0;
		balance=0;
	}

	Account(int accnumber,double balance)
	{
		this.accnumber=accnumber;
		this.balance=balance;
	}
}

class SBAccount extends Account
{
	SBAccount()
	{
		super();
	}

	SBAccount(int accnumber,double  init_balance)
	{
		super(accnumber,init_balance);
	}

	void deposit(double amount)
	{
		if(amount>0)
		{
			balance=balance+amount;
			System.out.println("Deposit Completed");
			System.out.println("Available balance after deposit"+balance);
		}
		else
		{
			System.out.println("Invalid amount");
		}
	}

	void withdraw(double amount)
	{
		if(balance>1000)
		{
			balance=balance-amount;
			System.out.println("Withdraw Completed");
			System.out.println("Available balance after withdraw"+balance);
		
		}
		

		else
		{
			System.out.println("Low balance");
		} 
	}
	
	void calc_interest()
	{
		balance=balance+balance*4/100;
		System.out.println("Available balance after interest credited"+balance);
	}
}

class FDAccount extends Account
{		
	int period;
	
	FDAccount()
	{
		super();
	}

	FDAccount(int accnumber,double deposit,int period)
	{
		super(accnumber,deposit);
		this.period=period;
	}

	double calc_interest()
	{
		double interest=balance*8.25/100;
		return interest;
	}

	void close()
	{
		balance=balance+calc_interest();
		System.out.println("Available balance after interest credited"+balance);
	}
}

class Customer
{
	int cust_id;
	String name,address;
	SBAccount s;
	FDAccount f;
	double amount;
	static int sbacc=12345;
	static int fdacc=67890;

	Scanner sc=new Scanner(System.in);
	Customer()
	{
		cust_id=0;
		name=null;
		address=null;
	}

	Customer(int cust_id,String name,String address)
	{
		this.cust_id=cust_id;
		this.name=name;
		this.address=address;
		System.out.println("account is created successfully");
		System.out.println("your customerid:"+cust_id);
	}

	void createAccount(int type)
	{
		if(type==1)
		{
			System.out.println("Enter intial amount to open account:");
			amount=sc.nextDouble();
			s=new SBAccount(sbacc++,amount);
		}

		else if(type==2) 
		{
			System.out.println("Enter intial amount and period to open account:");
			amount=sc.nextDouble();
			int period=sc.nextInt();
			f=new FDAccount(fdacc++,amount,period);
		}

		else
		{
			System.out.println("Invalid choice");
		}
	}

	void transaction(int type)
	{
		if(type==1)
		{
			System.out.println("Enter amount to withdraw :");
			amount=sc.nextDouble();
			s.withdraw(amount);
		}
		
		else if(type==2)
		{
			System.out.println("Enter amount to deposit :");
			amount=sc.nextDouble();
			s.deposit(amount);
		}
		
		else if(type==3)
		{
			s.calc_interest();
		}

		else if(type==4)
		{
			f.close();
		}

		else
		{
			System.out.println("Invalid choice");
		}
	}
}

class SimrenBank
{
	public static void main(String[] args)
	{
		Customer c[]=new Customer[5];
		int ch,ch1;
		String name;
		String address;
		int custid;
		Scanner sc=new Scanner(System.in);
		int i=0;
		do
		{
			System.out.println("-------------------------");
			System.out.println("	Simrenbank	");
			System.out.println("-------------------------");
			System.out.println("SBAccount---1");
			System.out.println("FDAccount---2");
			System.out.println("Exit---3");
			System.out.println("Enter Your choice");
			ch=sc.nextInt();
			switch(ch)
			{
				case 1:
				do{
					System.out.println("--------------");
					System.out.println("---SBAccount---");
					System.out.println("--------------");
					System.out.println("create---1");
					System.out.println("deposit---2");
					System.out.println("withdraw---3");
					System.out.println("calc Intereset---4");
					System.out.println("Exit---5");
					System.out.println("Enter Your choice");
					ch1=sc.nextInt();

					switch(ch1)
					{
						case 1:
							System.out.println("Enter name,address:");
							name=sc.next();
							address=sc.nextLine();
							sc.nextLine();
							c[i]=new Customer(i,name,address);
							c[i].createAccount(1);
							i++;
						break;
	
						case 2:
							System.out.println("Enter customer id:");
							custid=sc.nextInt();			
							c[custid].transaction(2);
						break;
	
						case 3:
							System.out.println("Enter customer id:");
							custid=sc.nextInt();			
							c[custid].transaction(1);
						break;

						case 4:	
							System.out.println("Enter customer id:");
							custid=sc.nextInt();			
							c[custid].transaction(3);
						break;

						case 5:
							break;
						default:
							System.out.println("Invalid choice");
					}
				}while(ch1!=5);
				break;
				case 2:
				do{
					System.out.println("--------------");
					System.out.println("---FDAccount---");
					System.out.println("--------------");
					System.out.println("create---1");
					System.out.println("close---2");
					System.out.println("Exit---3");
					System.out.println("Enter Your choice");
					ch1=sc.nextInt();
					switch(ch1)
					{
						case 1:
							System.out.println("Enter name,address:");
							name=sc.next();
							address=sc.nextLine();
							sc.nextLine();
							c[i]=new Customer(i,name,address);
							c[i].createAccount(2);
							i++;
						break;

						case 2:
							System.out.println("Enter customer id:");
							custid=sc.nextInt();			
							c[custid].transaction(4);
						break;

						case 3:
							break;
						default:
							System.out.println("Invalid choice");
					}
				}while(ch1!=3);
				break;
				
				case 3:
					break;

				case 4:
					System.out.println("Invalid choice");
			}			
		 }while(ch!=3);
	}
}
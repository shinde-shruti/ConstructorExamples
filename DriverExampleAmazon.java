class Address
{
   String lane;
    String locality;
    String city;
  int pincode;
  
  Address(String lane,String locality,String city,int pincode)
   {
     this.lane=lane;
      this.locality=locality;
      this.city=city;
      this.pincode=pincode;
    }
  public void displayAddress(){
        System.out.println("\n ADDRESS ");
        System.out.println("lane : "+lane);
       System.out.println("locality : "+locality);
      System.out.println("city : "+city);
     System.out.println("pincode : "+pincode);
  }
}

class Amazon
{
   String userName;
   String password;
   long contact;
    String email;
    Address address;//null

  Amazon(){
     super();
   }
  Amazon(String userName,String password,
          long contact, String email , Address address)
    {
        super();
     this.userName=userName;
      this.password=password;
      this.contact=contact;
      this.email=email;
      this.address=address;
   }
public void displayAmazon(){
      System.out.println("\n Amazone INFO ");
        System.out.println("UserName : "+userName);
       System.out.println("password : "+password);
      System.out.println("email : "+email);
      address.displayAddress();
    }
}
class Bank{
    String name;
    String ifscCode;
    long accountNum;
    double balance;
    Bank(String name,String ifscCode,double balance)
      {
       this.name=name;
      this.ifscCode=ifscCode;
      this.accountNum=345678456789l;
      this.balance=balance;
      }
 public void displayBank()
    {
       System.out.println("\n BANK INFO ");
        System.out.println("name : "+name);
       System.out.println("IFSC Code : "+ifscCode);
      System.out.println("AccountNUm : "+accountNum);
           System.out.println("Balance : "+balance);
    }
}
class AmazonPay extends Amazon
{
   String upiId;
   Bank bank;
    int pin;
   double wallet;

     //child AmazonPay Argu
   AmazonPay(String upiId,Bank bank, int pin,double wallet,
      String userName,String password,
          long contact, String email , Address address)
     {
      super(userName,password, contact,email ,address);
      this.upiId=upiId;
      this.bank=bank;
      this.pin=pin;
      this.wallet=wallet;
     }

 public void displayAmazonPay()
  {
     displayAmazon();
   System.out.println("\n AMAZON PAY ");
        System.out.println("UPIID : "+upiId);
      System.out.println("Pin : "+pin);
           System.out.println("Wallet : "+wallet+" rs.");
      bank.displayBank();
   }
 }
class DriverExampleAmazon
{
    public static void main(String args[])
   {
    Address address =new Address("JM Road","Deccan","Pune",411052);
    Bank bank=new Bank("Shruti Shinde","SBI1234567876",500000);
    AmazonPay pay=new AmazonPay("2345@ybl123",bank,1234,4000,
                               "Shruti Shinde","shruti123",9921824674l,
                               "shruti@gmail.com",address);
    pay.displayAmazonPay();
  }
}

      

       
   


      




    
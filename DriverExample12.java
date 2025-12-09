//parameterize constructor
class Google
{
   String firstName;
   String lastName;
   String email;
   long contact;
   String password;
   String dob;
   String gender;
   
   Google(String firstName,String lastName,String email,long 
            contact,String password,String dob,String gender)
   {
     super();//object class constructor
     this.firstName=firstName;
     this.lastName=lastName;
     this.email=email;
     this.contact=contact;
     this.password=password;
     this.dob=dob;
     this.gender=gender;

   }
    public void displayGoogle()
     {
        System.out.println("\n  GOOGLE ACCOUNT DETAILS ");
        System.out.println("UserName :"+firstName+" "+lastName);
        System.out.println("Email :  "+email);
        System.out.println("Contact :"+contact);
        System.out.println("DOB :"+dob);
        System.out.println("Gender :"+gender+" \n");
    }

}
class GoogleMeet extends Google{
   String hostName;
   String schedule;
    String link;
    String id;
   final int CAPACITY=100;
    int join;
   
   GoogleMeet(String firstName,String lastName,String email,long 
            contact,String password,String dob,String gender,
          String hostName,String schedule,String link,String id ,int join){
     super( firstName,lastName,email,contact,password,dob,gender);
     this.hostName=hostName;
     this.schedule=schedule;
      this.link=link;
      this.id=id;
      this.join=join;
    }
   public void displayGoogleMeet(){
        displayGoogle();
     System.out.println("\n  GOOGLE MEET DETAILS ");
        System.out.println("HostName :"+hostName);
        System.out.println("Schedule :  "+schedule);
        System.out.println("Link :"+link);
        System.out.println("ID :"+id);
          System.out.println("capacity :"+CAPACITY);
        System.out.println("Join :"+join+" \n");
   System.out.println("_____________________________________________________________");

        

  }
     
    
}
class GoogleClassroom extends Google{
  String subject;
  String name;
  String code;
  String trainer;
  int numberStudents;
   GoogleClassroom(String firstName,String lastName,String email,long 
            contact,String password,String dob,String gender,
                String subject,String name,String code,String trainer,int numberStudents){
           super(firstName,lastName,email,contact,password,dob,gender);
           this.subject=subject;
           this.name=name;
           this.code=code;
           this.trainer=trainer;
           this.numberStudents=numberStudents;
        }
   
    public void displayGoogleClassroom(){
      displayGoogle();
      System.out.println("\n  GOOGLE CLASS ROOM DETAILS ");
        System.out.println("Subject :"+subject);
        System.out.println("Name :  "+name);
        System.out.println("Code :"+code);
        System.out.println("Trainer :"+trainer);
        System.out.println("Number of Students :"+numberStudents+" \n");
      System.out.println("_____________________________________________________________");

      
     }
}
class Bank{
  String name;
  long number;
  double balance;
  Bank (String name,long number,double balance){
     this.name=name;
      this.number=number;
      this.balance=balance;
    }
public void displayBank(){
 System.out.println("\n Bank Details :");
 System.out.println("Name :"+name);
 System.out.println("Number :"+number);
 System.out.println("Balance : "+balance+"\n");
}
}
class GooglePay extends Google{
   long contact;
   String upiId;
   Bank bank=new Bank("SBI",9921824674l,500000);
    int pin;
    
 GooglePay(String firstName,String lastName,String email,long 
            contact,String password,String dob,String gender,
            long contact1 ,String upiId,int pin){
    super( firstName,lastName,email,contact,password,dob,gender);
    this.contact=contact1;
     this.upiId=upiId;
     this.pin=pin;
  }

  public void displayGooglePay(){
     displayGoogle();
     System.out.println("\n GooglePay Details ");
     System.out.println(" Contact : "+contact);
     System.out.println("UPIID :  "+upiId);
     System.out.println(" Pin : "+pin+"\n");
     bank.displayBank();
    System.out.println("_____________________________________________________________");
  }
}

class DriverExample12{
   public static void main(String  args []){
      GooglePay obj1=new GooglePay("Shruti","Shinde","shruti@gmail.com",9923452345l,"shruti123@gmail.com",
                                    "02/01/2004","female",7826374838l,"7387@ybl2324",1234);
       obj1.displayGooglePay();
      
     GoogleMeet obj2=new GoogleMeet("Shruti","Shinde","shruti@gmail.com",9923452345l,"shruti123@gmail.com",
                                    "02/01/2004","female","Shrikant sir","3:00 to 5:00","https:/googleMeet@#34457fvdsdh","SHE1234",120);
       obj2.displayGoogleMeet();
    

      GoogleClassroom obj3=new GoogleClassroom("Shruti","Shinde","shruti@gmail.com",9923452345l,"shruti123@gmail.com",
                                    "02/01/2004","female"," FULL STACK JAVA","JAVA","M65","Shrikant sir",120);
       obj3.displayGoogleClassroom();


      
  }
}



   
   
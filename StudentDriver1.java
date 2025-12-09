//prgm using no-argu constructor..
class Student
{
   String name;
   String email;
    long contact;
    
    Student(String name,String email,long contact)
     {
      this.name=name;
       this.email=email;
       this.contact=contact;

     }
    public void displayStudent()
    {
    System.out.println("Name : "+name+" Email : "+email+" Conatact : "+contact);
     }
}

class StudentDriver1
{
  public static void main(String args[])
  {
      Student obj1=new Student ("SHRUTI","shruti@gmail.com",9921824674l);
    Student obj2=new Student ("SHRUTI","shruti@gmail.com",9921824674l);
      obj1.displayStudent();
      obj2.displayStudent();
  }
}
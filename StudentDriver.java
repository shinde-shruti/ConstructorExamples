//prmg to call default constructor..
class Student
{
   String name;
   String email;
   
long contact;
   
    public void displayStudent()
    {
     System.out.print("Name : "+name+" Email : "+email+" Conatact : "+contact);
     }
}
 
class StudentDriver
{
 public static void main(String args[])
  {
    Student obj=new Student();
    obj.name="SHRUTI";
     obj.email="shrutijshinde12@gmail.com";
     obj.contact=9921824674l;
     obj.displayStudent();
}
}
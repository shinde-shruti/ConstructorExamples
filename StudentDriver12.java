//prgm for constructor overloading
class Student{
   String name;
   String email;
   String password;
   
    Student(String name){
      super();
      this.name=name;
   }
Student( String name,String email,String password)
{
   super();
  this.email=email;
  this.password=password;
}
public void displayStudent(){
   System.out.println("\n Student Details");
   System.out.println("Name : "+name);
   System.out.println("email : "+email);
   System.out.println("password : "+password);
}
}
class StudentDriver12{
    public static void main(String args[]){
       Student st=new Student("Shruti Shinde","shruti@gmail.com","shruti2134");
       st.displayStudent();
}
}     
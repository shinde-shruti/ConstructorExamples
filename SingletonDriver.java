//prgm for Singleton 
class ConnectionDatabase
{
  private static ConnectionDatabase obj;//null
  
   String username;
   String password;

 private ConnectionDatabase(String username,String passwor){
     super();
    this.username=username;
     this.password=password;
  }
  public static ConnectionDatabase getInstance(String username,String password){
       if(obj==null)
         {
            obj=new ConnectionDatabase(username,password);
        }
          return obj;
     }

  public void ConnectionWithDatabase(){
      System.out.println("USER YOU HAVE CONNECTED WITH DB");
     System.out.println("USERNAME : "+username+"\n password : "+password);
}
}
class SingletonDriver{
public static void main(String args []){
    String username="ADMIN";
   String password="admin";
   ConnectionDatabase obj1= ConnectionDatabase.getInstance(username,password);
   obj1.ConnectionWithDatabase(); 
    ConnectionDatabase obj2=ConnectionDatabase.getInstance(username,password);
    obj2.ConnectionWithDatabase();
}
}


















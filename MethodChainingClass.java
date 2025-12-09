//prgm for method chaining..
class MyInteger
{
  int number;
  MyInteger(int number){
    super();
    this.number=number;
   }
   public int displayInteger(){
       return number;  
}

public MyInteger removeEven(){
     String op="";
      for(int i=number;i>0;i/=10){
        int rem=i%10;
       if(rem%2==0)
          {
            op=rem+op;
          }
       }
     number=Integer.parseInt(op);
     return this;
  }

  public MyInteger removePrime(){
     String op="";
      for(int i=number;i>0;i/=10){
        int rem=i%10;
       if(rem!=2 && rem!=3 && rem!=5 && rem!=7)
          {
            op=rem+op;
          }
       }
      if(op==""){
        number=0;
        return this;
      }
     number=Integer.parseInt(op);
     return this;
  
}
   public MyInteger sumInteger(){
     int sum=0;
      for(int i=number;i>0;i/=10){
        int rem=i%10;
            sum+=sum;
          }
       number=sum;
       return this;
     }

   public MyInteger reverseNumber(){
     int rev=0;
      for(int i=number;i>0;i/=10){
        int rem=i%10;
           rev=rev*10+rem;
          }
       number=rev;
       return this;
     }
}

  class MethodChainingClass{
      public static void main(String [] args){
          MyInteger obj=new MyInteger(123456789); 
         obj.removePrime().removeEven().sumInteger().reverseNumber();
        obj.displayInteger();
   }
}







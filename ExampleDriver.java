//
class Example1
{
  Example1(){
    super();//object parent constructor
    System.out.println("example 1 parent constructor");  
}

}
class Example2 extends Example1
{
  Example2(){
    super();//Example1 parent constructor
    System.out.println("Example2 child constructor");  
}
}
class ExampleDriver
{
  public static void main(String args[])
   {
       System.out.println("START");
       System.out.println("ENDS");
    }
}
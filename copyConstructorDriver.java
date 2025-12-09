//prgm deep copy constructor
class Processor{
   String generation;
   String ram;
   double clockSpeed;
   String name;
 
   Processor(){
     super();
   }
    Processor(String generation,String ram, double clockSpeed, String name ){
     super();
      this.generation=generation;
      this.ram=ram;
      this.clockSpeed=clockSpeed;
      this.name=name;

   }
    //copy constructor
   Processor(Processor oldMobile ){
     super();
      this.generation=oldMobile.generation;
      this.ram=oldMobile.ram;
      this.clockSpeed=oldMobile.clockSpeed;
      this.name=oldMobile.name;

   }
 public void displayProcessor(){
   System.out.println("\n Processor Details");
   System.out.println("Name : "+name);
   System.out.println("Generation : "+generation);
   System.out.println("Ram : "+ram);
System.out.println("ClockSpeed : "+clockSpeed);
}
}
class Mobile extends Processor{
   String brand;
   String model;
   double price ;
   Processor processor;

    Mobile(){
       super();
     }

   Mobile(String brand,String model, double price , Processor processor){
       super();
       this.brand=brand;
      this.model=model;
      this.price=price;
      this.processor=processor;
      
     }
//copy constructor of mobile
  Mobile(Mobile oldMobile)
    {
       super(oldMobile.processor);
      this.brand=oldMobile.brand;// copied from old to new
      this.model=oldMobile.model;
      this.price=oldMobile.price;
      this.processor=oldMobile.processor;// reference
   }
public void displayMobile(){
   System.out.println("\n Mobile Details");
   System.out.println("brand : "+brand);
   System.out.println("Model : "+model);
   System.out.println("price : "+price);
    processor.displayProcessor();
 }
}
class DeepCopyConstructorDriver{
     public static void main(String args[]){
      Processor processor= new Processor("A19","8",4.04,"bionic");
    
     Mobile mobile=new Mobile("Apple","17Air",12900,processor);
     mobile.displayMobile();
     System.out.println("____________________________________");
     Mobile copy1= new Mobile(mobile);
     copy1.model="17pro";
     copy1.price=123000;
     copy1.displayMobile();
     System.out.println("____________________________________"); 
     copy1.processor.clockSpeed=0;
     copy1.displayMobile();
      System.out.println("____________________________________");
    // mobile.displayMobile();
   }
}

      
      
   



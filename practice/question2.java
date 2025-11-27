package practice;

class vehicle{
   protected String company;
   protected int model;
   public vehicle(String company,int model){
    this.company=company;
    this.model=model;
   }    
   public void drive(){
    System.out.println("Drive this car");
   }
}
class car extends vehicle{
    car(String company,int model){
        super(company,model);
    }
    @Override
    public void drive(){
        System.out.println("this will repair a car");
    }
}
public class question2 {
    public static void main(String[] args) {
        vehicle v1 = new car(null, 0);
        v1.drive();
    }
    
}

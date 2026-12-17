//Nantogmah Mufida Maltit
//22469559
//question 2
public class Taxi extends Vehicle{

    private boolean airConditioned;
   public Taxi( String registrationNumber, double baseFare, boolean airConditioned){
        super(registrationNumber,4, baseFare);
        this.airConditioned=airConditioned;
    }
@Override
    public  double calculateFare(double km){
       double fare =super.calculateFare(km);
       if (airConditioned){
           fare = fare*1.20;
       }
           return fare;

   }
}

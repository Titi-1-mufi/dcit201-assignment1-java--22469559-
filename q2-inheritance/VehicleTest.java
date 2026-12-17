//Nantogmah Mufida Maltit
//22469559
//question 2
public class VehicleTest {
    public static void main(String[] args) {
//Write VehicleTest.java. Store one of each vehicle type in a Vehicle[] array and,
// for each one,
// print its details and its fare for a 20 km trip.
        Vehicle V=new Vehicle("v288",3,30);
        Trotro T=new Trotro("T6536",23,3.50,"Accra-Tema");
        Taxi Tx=new Taxi("Tx526",15.00,true);
        IntercityBus Ib=new IntercityBus("Ib253",74,245,"STC");
        VipBus Vb=new VipBus("Vb2535",45,102,"VIP");

        Vehicle[] vehicles={V,T,Tx,Ib,Vb};
        for (Vehicle v:vehicles){
            System.out.println(v.getDetails());
            System.out.println("20Km Fare:GHS"+v.calculateFare(20));
        }
    }
}

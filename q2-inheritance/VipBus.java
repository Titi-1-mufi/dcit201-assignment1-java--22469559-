//Nantogmah Mufida Maltit
//22469559
//question 2
public class VipBus extends IntercityBus{
    private boolean hasWifi;

    public VipBus(String registrationNumber,int capacity, double baseFare,String company){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi=hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km)*1.5;
    }
    @Override
    public String getDetails(){
        return super.getDetails()+"|Wifi:"+ hasWifi;
    }
}

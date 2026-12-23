public class BillCalculator{
 
 private double previousReading;
 private double currentReading;
 private double ratePerUnit;

public BillCalculator(double previousReading,double currentReading){
 this.previousReading=previousReading;
 this.currentReading=currentReading;

}
public double getPreviousReading(){return previousReading;}
public double getCurrentReading(){return currentReading;}

public double calculteUnits(){
      return currentReading-previousReading;
}
public double calculateElectricityCharges(){
  return calculteUnits()*20;
}
public double calculateTax(){
 return calculateElectricityCharges()*0.10;

}
public double calculateTotalBills(){
   return calculateElectricityCharges()+calculateTax()+500;

}

public String toString(){
 return "Units:"+calculteUnits()+
        "\nCharges:"+calculateElectricityCharges()+
        "\nTax:"+calculateTax()+
         "\nTotal Bill:"+ calculateTotalBills();



}


}
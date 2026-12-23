public class Customer{

 private String customerName;
 private String customerID;
 private String meterNumber;
 private String connectionType;

public Customer(String customerName,String customerID,String meterNumber,String connectionType){
 this.customerName=customerName;
 this.customerID=customerID;
 this.meterNumber=meterNumber;
 this.connectionType=connectionType;

}

public void setCustomerName(String name){this.customerName=name;}
public void setCustomerID(String id){this.customerID=id;}
public void setMeterNumber(String number){this.meterNumber=number;}
public void setConnectionType(String type){this.connectionType=type;}

public String getCustomerName(){return customerName;}
public String getCustomerID(){return customerID;}
public String getMeterNumber(){return meterNumber;}
public String getConnectionType(){return connectionType;}

public String toString(){
   return "Customer Name:"+customerName+
          "\nCustomer ID:"+customerID+
          "\nMeter Number:"+meterNumber+
          "\nConnection Type:"+connectionType;


}

}
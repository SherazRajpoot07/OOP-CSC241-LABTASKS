public class BankPayment extends Payment{
    String bankName;
public BankPayment(double amount,String transactionId,String bankName){
    super(amount,transactionId);
    this.bankName=bankName;
}
@Override
public void processPayment(){
    System.out.println("Through Bank");

}
@Override
public void displayDetails(){

        super.displayDetails();
         System.out.println("Bank Name:"+bankName);
         processPayment();
   }
}
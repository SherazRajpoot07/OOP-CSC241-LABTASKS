public abstract class Payment{
   double amount;
   String transactionId;
   public Payment(double amount,String transactionId){
    this.amount=amount;
    this.transactionId=transactionId;
   }
   abstract void processPayment();
   public void displayDetails(){
     System.out.println("Transaction Id:"+transactionId);
     System.out.println("Amount:"+amount);
     

   }



}
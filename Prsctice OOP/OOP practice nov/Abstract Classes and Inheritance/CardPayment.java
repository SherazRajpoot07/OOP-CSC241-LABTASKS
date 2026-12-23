public class CardPayment extends Payment{
    int cardNumber;
public CardPayment(double amount,String transactionId,int cardNumber){
    super(amount,transactionId);
    this.cardNumber=cardNumber;
}
@Override
public void processPayment(){
    System.out.println("Through card");

}
@Override
public void displayDetails(){

        super.displayDetails();
         System.out.println("Card number:"+cardNumber);
         processPayment();
   }
}
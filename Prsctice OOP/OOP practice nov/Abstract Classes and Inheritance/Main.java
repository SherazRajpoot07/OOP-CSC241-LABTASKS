public class Main{
    public static void main(String args[]){
        Payment []payments={
          new BankPayment(50000,"@13","AL HABIB"),
          new CardPayment(45000,"@13",9)
        };

       for(Payment p:payments){
          p.displayDetails();
         

       } 
    }
}
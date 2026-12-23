public class Main{

      public static void main(String[] args) {

        MultiFunctionPrinter mp = new MultiFunctionPrinter();

        Printable p = new MultiFunctionPrinter();

        Scannable s = new MultiFunctionPrinter();

        mp.printDetails();

        p.printDetails();
      

        s.scanDocument();
    }
}

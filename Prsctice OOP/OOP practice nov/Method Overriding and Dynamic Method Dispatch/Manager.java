public class Manager extends Employee{
    @Override
    public void calculateBonus(double salary){
 System.out.println("Bonus:"+(salary/ 100)*20);

}

}
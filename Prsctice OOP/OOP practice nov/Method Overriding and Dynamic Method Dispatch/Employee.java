public class Employee{
    String name;
    double salary;

public void calculateBonus(double salary){
 System.out.println((salary/ 100)*5);

}
public void displayDetails(){
 System.out.printf("Name:%s%n Salary:%.f",name,salary);

}

}
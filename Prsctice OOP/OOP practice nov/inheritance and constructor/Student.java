public class Student extends Person{
    int rollNo;
    double cgpa;
    public Student(String name,int age,int rollNo,double cgpa){
        super(name,age);
        this.rollNo=rollNo;
        this.cgpa=cgpa;
    }
public void displayStudent(){
    super.displayPerson();
      System.out.printf("Roll No:%d%n Cgpa:%.2f%n",rollNo,cgpa);


}
}
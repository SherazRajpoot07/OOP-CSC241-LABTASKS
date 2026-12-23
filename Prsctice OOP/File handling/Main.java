import java.io.*;


public class Main {

    public static void main(String[] args) {
        String name = "Ahmed";
        int age = 21;
        double cgpa = 3.51;
        
        String[] names = {"Ali", "Ahmed", "Usman"};

        int[] ages = {20, 21, 19};


        try {

            FileWriter writer = new FileWriter("student.txt",true);

            writer.write("Hello Java File Handling!\n");
            writer.write("Name: Ali\n");
            writer.write("Age: 20\n");
            writer.write("Department: AI\n");
            writer.write("University: COMSATS");
            writer.write("Name: " + name + "\n");
            writer.write("Age: " + age + "\n");
            writer.write("CGPA: " + cgpa);
           for (int i = 0; i < names.length; i++) {

                writer.write("Student " + (i + 1) + "\n");

                writer.write("Name: " + names[i] + "\n");

                writer.write("Age: " + ages[i] + "\n");

                writer.write("----------------\n");
}


            writer.close();

            System.out.println("Data written successfully");
           
 	    BufferedReader reader =
                new BufferedReader(new FileReader("student.txt"));

            String line;

            while((line = reader.readLine())!=null){

            System.out.println(line);
}

            reader.close();

        }
        catch (IOException e) {

            System.out.println("An error occurred");
            System.out.println(e.getMessage());

        }
       
    }
}
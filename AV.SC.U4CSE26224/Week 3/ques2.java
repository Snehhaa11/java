import java.util.Scanner;
class ques2 {
        public static void main(String[] args) {
                Scanner input = new Scanner(System.in);

                //Getting student name
                 System.out.print("Enter the student name: ");
                String Sname= input.nextLine();
                
                //Getting roll no
                System.out.print("Enter the student roll number: ");
                int roll = input.nextInt();

                //Getting marks
                System.out.print("Enter the marks of maths: ");
                float maths = input.nextFloat();
                System.out.print("Enter the marks of physics: ");
                float physics = input.nextFloat();
                 System.out.print("Enter the marks of java: ");
                float java = input.nextFloat();

                //Calculating total marks
                float totalmarks = maths + physics + java;

                 //Calculating percentage
                 float percentage = (totalmarks / 300) * 100;

                
                 //Showing report card
                System.out.println("The report card:");
                System.out.println("The student name is: "+Sname);
                System.out.println("The  student roll number is: "+roll);
                System.out.println("The total marks are: "+totalmarks);
                System.out.println("The percentage is: "+percentage+"%");

                //Calculate pass or fail
                if (percentage >= 40) {
                    System.out.println("The student has passed with percentage: " + percentage + "%");
                } else {
                   System.out.println("The student has failed with percentage: " + percentage + "%");
                }


                input.close();

        }
}
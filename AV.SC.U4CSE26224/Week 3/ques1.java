import java.util.Scanner;

class Input {
    public static void main(String[] args) {
    	
        Scanner input = new Scanner(System.in);
    	
        // Getting Restaurant name
        System.out.print("Enter the restaurant name: ");
        String restaurant= input.next();
        
        //Getting Total bill
        System.out.print("Enter the total bill amount: ");
        float bill = input.nextFloat();

        //Getting tip percentage
        System.out.print("Enter the tip percentage: ");
        float tip = input.nextFloat();

        //Getting number of people
        System.out.print("Enter the number of people: ");
        int number = input.nextInt();

        //Calculating total
        float total=(bill+(tip/100*bill));

        //Showing reciept
        System.out.println("Restaurant name: "+restaurant);
        System.out.println("The  total bill amount: "+bill);
        System.out.println("The tip percentage: "+tip);
        System.out.println("The number of people: "+number);
        System.out.println("The final amount: "+total);
        System.out.println("Each person owes: "+(total/number));

        //closing 
        input.close();

    }
}
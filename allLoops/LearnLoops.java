package allLoops;


import java.util.Scanner;

public class LearnLoops{
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in);
        Boolean input;
        do{
            input = false;
            int sum =0; 
            System.out.print("Enter the Number : ");
            int num = sc.nextInt();
            for(int i=0; i<=num; i++){
                sum += num;
            }
            System.out.println("Sum of the given number : " +sum );
            double avg = (double) (sum/num);
            System.out.println("Average of given number : "+avg);
            System.out.println("Do you want to continue (true/false):");
            Boolean inputC = sc.nextBoolean();
            input = inputC;
        }
        
        while(input == true);
    }
}

        

        
import java.util.Scanner;

public class ForLoop {
    public static void main (String [] args ){
        Scanner scanner = new Scanner(System.in);

        float number, result;
        
        System.out.println("Enter a number");
        number = scanner.nextFloat();
        
        for ( i = 1; i <= 10; i++){
            
            result = number * i;

            System.out.println(i);
            
        }  
    }
}
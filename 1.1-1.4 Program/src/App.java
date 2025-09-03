import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        // promts user for number of seconds
        System.out.println("Please type in the number of seconds that you would like you be put in to hour, minute, and second format in the input box below.");
        // construcs new scanner
        Scanner scan = new Scanner(System.in);
        // creats the variable int userinput and sets it to the users input
        int userinput = scan.nextInt();
        scan.close();
        // creating variables
        int temp;
        int hours; 
        int minutes;
        int seconds;
        
        // calculates the hours minutes and secounds 
        hours = userinput / 3600;
        temp = userinput % 3600;
        minutes = temp / 60;
        seconds = temp % 60;
        System.out.print(userinput+" seconds is equal to "+hours + " Hours ");
        System.out.print(minutes + " Minutes ");
        System.out.println(seconds + " Seconds ");
        
        
    

        
        
    }
}

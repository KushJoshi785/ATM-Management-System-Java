import java.net.Socket;
import java.util.Scanner;
class ATM_PROJECT{
   static int ID = 56;
   static String  PASS = "xy54@64/";
   static int balance = 1700000;
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Enter in Your ATM Sir/Mam");
                 System.out.println("Which feature you want to check ");
        System.out.println("Select from the Option");
        System.out.println( " 1 -> Check Your Balance"+ "\n" + " 2 ->Add in your Balance" +"\n" +"3 ->Cash from your Bank "+"\n" +" 4 -> Exit" );
        int input = sc.nextInt();
        switch (input) {
            case 1:{
                System.out.println("Checking Your Balance");
               System.out.println("Enter your ID Number");
                int id = sc.nextInt();
               System.out.println("Enter your PASSWARD Sir/Mam");
             String cod = sc.next();
             if(id == ID && cod.equals(PASS)){
                System.out.println("Your Availabele Balane is ");
                System.out.println(balance);
                System.out.println("Thanks for Visiting");
             }
             else {
                System.out.println("INCORRECT PASSWARD");
             }
                break;
            }
                case 2: {
                System.out.println("Adding in your Balance");
                System.out.println("Enter Your ID Number");
              int  id = sc.nextInt();
               System.out.println("Enter your PASSWARD Sir/Mam");
             String cod = sc.next();
             if(id == ID && cod.equals(PASS)){
                System.out.println("How much amount you want to add ");
               int num = sc.nextInt();
               balance +=num;
               System.out.println("Balance Add Sucessfuly");
             }else {
                System.out.println("Invalid PASSWARD");
             }
                break ;
            }
                case 3 :{
                    System.out.println("Cashing from your Bank");
                    System.out.println("Enter Your ID Number");
                    int id = sc.nextInt();
               System.out.println("Enter your PASSWARD Sir/Mam");
             String cod = sc.next();
             if(id == ID && cod.equals(PASS)){
               System.out.println("How amount you want to take");
               int num = sc.nextInt();
              balance -=num;
              System.out.println("Sucessudfuly Debit");
             }
             else {
            System.out.println("Invalid Password");
             }
                    break;
                }
                case 4:{
                    System.out.println("Thankyou for Visiting");
                    return ;
                }
            default:
                System.out.println("Invalid Button");
                break;    
        }
        }
    
    }
}
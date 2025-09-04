import java.util.*;
public class slot {
    public static void main(String[] args) {
        int balance=1000,bet,profit;
        String[] symbol={"🍒", "🍋", "🍉"};
        String[] choose;
        String Exit;
        Scanner input=new Scanner(System.in);
        while (true) { 
            System.out.println("-----------------------------------");
            System.out.println("|    Welcome to Slot Machine!     |");
            System.out.println("-----------------------------------");
            System.out.println("");
            System.out.println("🍒 🍋 🍉 ");
            System.out.print("Enter the Bet amount : ");
            bet=input.nextInt();
            input.nextLine();
            if(balance<=0){
                System.out.println("insufficient balance ");
                break;
            }else if (bet>balance) {
                System.out.println("your Bet amount is greater than balance ...,");
                continue;             
            }else{
                balance-=bet;
                choose = choose();
                profit=result(choose,bet);
                balance+=profit;
               System.out.println("Reels: " + Arrays.toString(choose));

                if(profit>0){
                    System.out.println("you Win..,");
                    System.out.println("Balance : "+balance);
                }else{
                    System.out.println("you lose the round");
                }
                System.out.println("");
                System.out.print("you need to condinue the game Y/N : " );
                Exit=input.nextLine().toUpperCase();
                if(Exit.equals("N")){
                    System.out.println("Game over !");
                    break;
                }
            }  
        }

    }static String[] choose(){
        String[] symbol={"🍒", "🍋", "🍉"};
        Random random=new Random();
        String[] Report = new String[3];
        for(int i=0;i<3;i++){
            Report[i]=symbol[random.nextInt(3)];
        }
        return Report;
    }
    static int result(String[] choose,int bit){
        int profit=0;
        if(choose[0].equals(choose[1]) && choose[1].equals(choose[2])){
            switch(choose[0]){
                case "🍒"-> profit=bit*3;
                case "🍋"-> profit=bit*5;
                case "🍉"-> profit=bit*6;
            } 
        }else if(choose[0].equals(choose[1]) || choose[1].equals(choose[2]) ||choose[0].equals(choose[2])){
            String matched = choose[0].equals(choose[1]) ? choose[0] :
                            choose[1].equals(choose[2]) ? choose[1] : choose[0];
            switch(matched){
                case "🍒"->  profit=bit*2;
                case "🍋"-> profit=bit*3;
                case "🍉"-> profit=bit*4;
            } 
        }
        return profit;

    }
    
}

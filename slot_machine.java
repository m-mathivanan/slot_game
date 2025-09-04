import java.util.*;
class slot_machine{
        public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        int balance=1000,Bet,exit,profit=0;
        System.out.println("-----------------------------------");
        System.out.println("|    Welcome to Slot Machine!     |");
        System.out.println("-----------------------------------");
        System.out.println("");
        while(true){
        if(balance>0){
            System.out.print("enter the Bet amount : ");
            Bet=input.nextInt();
            String[] a = {"🍒", "🍋", "🍉"};
            Random  random=new Random();
            if(Bet<=balance && Bet>0){
                balance-=Bet;
                System.out.println("");
                System.out.print("Press 1 to spin...");
                int loop=input.nextInt();
                if(loop==1){
                    String b=a[random.nextInt(a.length)];
                    String c=a[random.nextInt(a.length)];
                    String d=a[random.nextInt(a.length)];
                    if(c.equals(b) && d.equals(c)){
                        System.out.println("Reels: [" + b + "] [" + c + "] [" + d + "]");
                        System.out.println("you win..,");
                        profit=Bet*3;
                        balance+=profit;
                    }else if(b.equals(c) || c.equals(d) || b.equals(d)){
                        System.out.println("Reels: [" + b + "] [" + c + "] [" + d + "]");
                        System.out.println("👍 You got a pair!");
                         profit=Bet*2;
                        balance+=profit;
                    }else{
                        System.out.println("Reels: [" + b + "] [" + c + "] [" + d + "]");
                        System.out.println("😢 No match, try again!");
                    }
                }
            }else{
                System.out.println("unable to play(where bit is greater then balance or bit amount is zero ..,)");
            }
        }
        System.out.println("balance : "+balance);
        System.out.println("");
        System.out.print("need to play again(press 1) or Exit (press 0) : ");
        exit=input.nextInt();
        if(exit==0){
            System.out.println("Game over...!");
             break;
        }
        System.out.println("");
    }
    }
}
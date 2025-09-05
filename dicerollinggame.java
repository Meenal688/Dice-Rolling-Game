import java.util.*;

public class dicerollinggame {
    public static void main(String[] args) {
        System.out.println("                                       -: DICE ROLLING GAME :-\n");
        System.out.println("                         WELCOME TO DICE ROLLING GAME - Ready... Set... ROLL!\n");
        String name;
        System.out.print("Enter your name to roll in style! : \n");
        Scanner d = new Scanner(System.in);
        name=d.nextLine();

        System.out.println("                           Welcome, " + name + "! Lets begin the rolling!\n");
        
        String roll=" ";
       
        Scanner d1 = new Scanner(System.in);
       
        while(!roll.equalsIgnoreCase("ROLL")){
             System.out.println("Ready to roll? Type 'ROLL' and lets go!");
              roll=d1.nextLine();
            System.out.println("\n                           Rolling the Dice...Best of luck "+name+" !\n");
        
        if(!roll.equalsIgnoreCase("ROLL")){
            System.out.println("You did not type 'Roll' , type 'Roll' to start the game!!\n");
        }
    }

        System.out.println("One roll or many? Type how many times you dare to roll!");
        int a;
        Scanner d2 = new Scanner(System.in);
        a=d2.nextInt();

       System.out.println(                                                 "\n                         Unleashing the power of " + a + " dice rolls! Lets roll it!\n");
    
       int score=0;
      
       Scanner sc = new Scanner(System.in);
       System.out.println("Press ENTER to roll the dice!!");
       sc.nextLine();
       
       int dice1 = (int)(Math.random()*6)+1;
       int dice2 = (int)(Math.random()*6)+1;
       int sum = dice1+dice2;

       for(int i=1;i<=a;i++){
       System.out.println("You Rolled the dice...");
       System.out.println("Dice 1 : "+dice1);
       showdices(dice1);
       System.out.println("Dice 2 : "+dice2);
       showdices(dice2);

       if(sum%2==0){
        score = score+2;
        System.out.println("Even sum !! , +2 points\n");
       }
       else{
        score = score-1;
        System.out.println("Odd sum !! , -1 point\n");
       }
    }

       System.out.println("Current Score of rolling : "+score+"\n");
       if(score==10){
        System.out.println("Boom! You rolled to glory!\n");
       }
       else{
        System.out.println("Game Over! Better luck next roll!\n");
       }
    }
       public static void showdices(int number){
        switch(number){
            case 1:
            System.out.println("+-------+");
            System.out.println("|       |");
            System.out.println("|   o   |");
            System.out.println("|       |");
            System.out.println("+-------+");
            break;
            
            case 2:
            System.out.println("+-------+");
            System.out.println("|   o   |");
            System.out.println("|   o   |");
            System.out.println("|       |");
            System.out.println("+-------+");
            break;

            case 3:
            System.out.println("+-------+");
            System.out.println("|   o   |");
            System.out.println("|   o   |");
            System.out.println("|   o   |");
            System.out.println("+-------+");
            break;
            
            case 4:
            System.out.println("+-------+");
            System.out.println("| o   o |");
            System.out.println("|       |");
            System.out.println("| o   o |");
            System.out.println("+-------+");
            break;

            case 5:
            System.out.println("+-------+");
            System.out.println("| o   o |");
            System.out.println("|   o   |");
            System.out.println("| o   o |");
            System.out.println("+-------+");
            break;

            case 6:
            System.out.println("+-------+");
            System.out.println("| o   o |");
            System.out.println("| o   o |");
            System.out.println("| o   o |");
            System.out.println("+-------+");
            break;

        }
       }
    }


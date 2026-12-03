import java.util.Random;
import java.util.Scanner;

public class RoyalRush {
    // initializes variables.
    Player player;
    int betAmmount;
    Scanner input = new Scanner(System.in);
    Random rand = new Random();
    int round = 1;
    int guess;
    int spotLanded;
    char playing;
    char playAgain;
    boolean Alive = true;
    //playgame method to start the game
    public void playGame(Player player){
 if (player.getMoney() < 5){
            System.out.println("you dont have enough chips time too cash out.");
            return;
        }
        System.out.println("what is your bet minimum is 5 chips max is 500 chips?");
        betAmmount = input.nextInt();
        while (!player.checkBet(betAmmount) || betAmmount < 5 || betAmmount > 500){
            betAmmount = input.nextInt();
        }
        player.subtractMoney(betAmmount);
        while (Alive){
     System.out.println("What is your guess it is round " + round + " Guess between 0 and " +((round*round)+round));
     guess = input.nextInt();
     spotLanded = rand.nextInt((round*round)+round +1);
     while (guess<0 || guess > (round*round)+round){
        System.out.println("Thats not a valid guess please guess between 0 and " + ((round*round)+round));
        guess = input.nextInt();
     } 
     if(guess == spotLanded){
        betAmmount = betAmmount*2;
        System.out.println("Nice you won the " + round  + " your bet is now " + betAmmount + " if you cashout now you will have " + (player.getMoney()+betAmmount) + " Do you want to go to round " + (round+1) + " yes (Y) or cashout now (n)");
        playing = input.next().charAt(0);
        while (playing != 'y' && playing != 'Y' &&playing != 'n' &&playing != 'N'){
            System.out.println("please enter a valid input Y to go to round "+ (round +1) + " N to cashout");
            playing = input.next().charAt(0);
        }
        if (playing == 'y' || playing =='Y'){
            round = round+1;
        } else {
            player.addMoney(betAmmount);
            System.out.println("Congrats you cashed out before dying you now have " + player.getMoney() + " chips.");
Alive = false;
round = 1;
        }
     } else {
        System.out.println("Sorry that was the wrong guess you died You lost your bet you now have " + player.getMoney() + " chips.");
        Alive = false;
        round =1;
     }
    }
    }
    public RoyalRush(Player player){
        this.player = player;
        
do {
    Alive = true;
        round = 1;
        playGame(player);
        System.out.println("Do you want to play again? yes (Y) no (N)");
    playAgain = input.next().charAt(0);
    while (playAgain != 'y' &&playAgain != 'Y' &&playAgain != 'n' &&playAgain != 'N'){
        System.out.println("plese enter a valid input yes (Y) no (N)");
        playAgain = input.next().charAt(0);
    }
} while (playAgain == 'y' || playAgain == 'Y');
    }
}

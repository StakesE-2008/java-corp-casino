import java.util.Random;
import java.util.Scanner;

public class Slots {
    Random rand = new Random();
    Scanner input = new Scanner(System.in);
    int slot1, slot2, slot3;
    Player player;
    int playerBet;
    char playAgain;
    // Array called wheel that holds all slot numbers each whell has 5 1's and 2's 4 3's 3 4's 2 5's and 1 7
    int[][] wheel = {
            { 7, 7, 7 },
            { 5, 5, 5 },
            { 5, 5, 5 },
            { 4, 4, 4 },
            { 4, 4, 4 },
            { 4, 4, 4 },
            { 3, 3, 3 },
            { 3, 3, 3 },
            { 3, 3, 3 },
            { 3, 3, 3 },
            { 2, 2, 2 },
            { 2, 2, 2 },
            { 2, 2, 2 },
            { 2, 2, 2 },
            { 2, 2, 2 },
            { 1, 1, 1 },
            { 1, 1, 1 },
            { 1, 1, 1 },
            { 1, 1, 1 },
            { 1, 1, 1 },

    };
// method to roll the Slots
    public void rollSlots(Player player) {
System.out.println("how much do you want too bet? min 5 max 500");
playerBet = input.nextInt();
while (!player.checkBet(playerBet) || playerBet < 5 || playerBet > 500){
            playerBet = input.nextInt();
        }
        player.subtractMoney(playerBet);
slot1 = wheel[rand.nextInt(20)][0];
slot2 = wheel[rand.nextInt(20)][1];
slot3 = wheel[rand.nextInt(20)][2];
System.out.println(slot1 +" " + slot2 + " " + slot3);
    }
    // method to check if You win the slots and 
 public void checkWin(){
    if(checkForThreeSymbols(slot3, slot2, slot1)){
        if (slot1 == 1){
            player.addMoney(playerBet * 4);
System.out.println("Congrats you won 3x your bet you rolled 3 1's. You now have " + player.getMoney() + " chips.");
        }else if (slot1 ==2){
player.addMoney(playerBet * 6);
System.out.println("Congrats you won 5x your bet you rolled 3 2's. You now have " + player.getMoney() + " chips.");
        }else if (slot1 ==3){
player.addMoney(playerBet * 11);
System.out.println("Congrats you won 10x your bet you rolled 3 3's. You now have " + player.getMoney() + " chips.");
        }else if (slot1 ==4){
player.addMoney(playerBet * 16);
System.out.println("Congrats you won 15x your bet you rolled 3 4's. You now have " + player.getMoney() + " chips.");
        }else if (slot1 ==5){
            player.addMoney(playerBet * 26);
System.out.println("Congrats you won 25x your bet you rolled 3 5's. You now have " + player.getMoney() + " chips.");
        }else if (slot1 ==7){
            player.addMoney(playerBet * 51);
System.out.println("Congrats you won 50x your bet you rolled 3 7's. You now have " + player.getMoney() + " chips.");
        }
    } else if (checkForTwoSymbols(slot3, slot2, slot1)){
    if ((slot1 == 1 && slot2 ==1) || (slot1 == 1 && slot3 ==1) || (slot2 == 1 && slot3 ==1) || (slot1 == 2 && slot2 ==2) || (slot1 == 2 && slot3 ==2) || (slot2 == 2 && slot3 ==2) ){
player.addMoney(playerBet);
System.out.println(" you pushed your bet because you rolled a pair of low numbers (1-2). You now have " + player.getMoney() + " chips.");
    }else {
        System.out.println("Sorry you didnt win you now have  " + player.getMoney()  + " chips.");
    }
    } else {
        System.out.println("Sorry you didnt win you now have  " + player.getMoney()  + " chips.");
    }
 }
 // method to check for three symbols on the same wheel 
 public boolean checkForThreeSymbols(int num1, int num2,int num3){
if(num1 == num2 && num2 == num3){
    return true;
}
else {
    return false;
}
 }
  // method to check for two symbols on the same wheel 
 public boolean checkForTwoSymbols(int num1, int num2,int num3){
if(num1 == num2 || num1 == num3 || num2 == num3){
    return true;
}
else {
    return false;
}
 }
// constructor class for slots to run the game
    public Slots(Player player) {
        do{
        if (player.getMoney() < 5){
            System.out.println("you cant afford any games time to cash out");
            return;
        }
this.player = player;
rollSlots(player);
checkWin();
System.out.println("Do you want to play again? yes (Y) no (N)");
    playAgain = input.next().charAt(0);
    while (playAgain != 'y' &&playAgain != 'Y' &&playAgain != 'n' &&playAgain != 'N'){
        System.out.println("plese enter a valid input yes (Y) no (N)");
        playAgain = input.next().charAt(0);
    }
} while (playAgain == 'y' || playAgain == 'Y');
    }
}

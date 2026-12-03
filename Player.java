import java.util.Scanner;

public class Player {
    Scanner input = new Scanner(System.in);
    private int playerMoney;

    public Player() {
        System.out.println("How much in chips do you want? (minimum 5)");
        playerMoney = input.nextInt();
        while (playerMoney < 5) {
            System.out.println("Please enter at least 5 chips:");
            playerMoney = input.nextInt();
        }
    }

    public int getMoney() {
        return playerMoney;
    }

    public void addMoney(int money) {
        playerMoney += money;
    }

    public void subtractMoney(int money) {
        playerMoney -= money;
    }

    public boolean checkBet(int betammount) {
        if (betammount < 5 || betammount > 500 || playerMoney - betammount < 0) {
            System.out.println("That's not a valid bet. You must have enough chips and bet between 5 and 500 chips. You currently have " + playerMoney + " chips.");
            return false;
        } else {
            return true;
        }
    }
}
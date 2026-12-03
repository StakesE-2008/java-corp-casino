import java.util.Scanner;

public class JavaCorpCasino {
    public static void main(String[] args) {
        int gameChoice;
        boolean playing = true;
        char choice;
        Scanner input = new Scanner(System.in);
        Player player = new Player();

        while (playing) {
            if (player.getMoney() < 5) {
                System.out.println("You have fewer than 5 chips left. Time to cash out!");
                break;
            }
            System.out.println(
                    "What game do you want too play. Blackjack(1) Roulette(2) TeenPatti(3) Slots(4) or RoyalRush(5)");
            gameChoice = input.nextInt();
            while (gameChoice < 1 || gameChoice > 5) {
                System.out.println(
                        "Please enter a valid game. Blackjack(1) Roulette(2) TeenPatti(3) Slots(4) or RoyalRush(5)");
                gameChoice = input.nextInt();
            }
            switch (gameChoice) {
                case 1:
                    BlackJack game = new BlackJack(player);
                    break;
                case 2:
                    Roulette game2 = new Roulette(player);
                    break;

                case 3:
                    TeenPatti game3 = new TeenPatti(player);
                    break;
                case 4:
                    Slots game4 = new Slots(player);
                    break;

                case 5:
                    RoyalRush game5 = new RoyalRush(player);
                    break;
            }
    System.out.println("do you want too play another game? yes (y) no (n)");
    choice = input.next().charAt(0);
    while (choice != 'y' && choice != 'Y' && choice != 'n' && choice != 'N'){
        System.out.println("Please enter a valid input. do you want too play another game? yes (y) no (n)");
       choice = input.next().charAt(0);
    }
    if (choice == 'y' || choice == 'Y'){
        playing = true;
    }else {
        playing = false;
        System.out.println("You chose too leave the casino I hope you had a grat time you left with " + player.getMoney() + " chips.");
    }
        }
    }
}
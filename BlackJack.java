
//import java classes
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

// start of the BlackJack class
public class BlackJack {

    enum Suite {
        CLUBS,
        DIAMONDS,
        HEARTS,
        SPADES
    }

    // iniializes Hand class to keep track of player and dealer hands
    class Hand {
        ArrayList<Card> cards = new ArrayList<Card>();
        // handsize starts at -1 because Arrays start at 0
        int handSize = -1;
        int totalScore = 0;

        // initializes addCardToHand method inside the Hand class to add cards to the
        // Arrays add to the hands total score and increment handsize
        public void addCardToHand(Card card) {
            totalScore += card.value;
            handSize += 1;
            cards.add(card);
        }

        public void resetHand() {
            cards.clear();
            handSize = -1;
            totalScore = 0;
        }
    }

    // method to draw a players card
    public void drawacard(Hand hand, boolean isdealer) {
        // Create a new card
        // Card card = new Card();
        Card card = deck.drawAcard();
        // Add the card to the hand
        if (!isdealer) {
            // runs checckard method with false boolean if isn't dealer
            checkcard(card, false);
            // adds the card to players hand
            hand.addCardToHand(card);
            // print out the player's hand
            System.out.print("Your hand: ");
            while (cardsDisplayed <= playerhand.handSize) {
                if (playerhand.cards.get(cardsDisplayed).isFaceCard()) {
                    System.out.print(playerhand.cards.get(cardsDisplayed).facecard + " ");
                } else {
                    System.out.print(playerhand.cards.get(cardsDisplayed).value + " ");
                }
                cardsDisplayed += 1;
            }
            System.out.println();
            cardsDisplayed = 0;
        } else {
            // runs checkard with true boolean if is dealer
            checkcard(card, true);
            // cards.add(card);
            // dealerhand.handSize++;
            // adds the card to the dealers hand
            hand.addCardToHand(card);
        }

    }

    // method to check cards
    public char checkcard(Card card, boolean isDealer) {

        // switch statement that will assign a faecard value change the card value and
        // change hasfacecard to true for whatever input it has
        switch (card.value) {
            case ACE:
                card.facecard = 'A';

                // only does this if statement if isdealer is positive
                if (isDealer) {
                    if (dealerhand.totalScore + 11 > blackjack) {
                        card.value = 1;
                    } else {
                        card.value = 11;
                    }
                }
                break;
            case JACK:
                card.facecard = 'J';
                card.value = 10;

                break;
            case QUEEN:
                card.facecard = 'Q';
                card.value = 10;

                break;
            case KING:
                card.facecard = 'K';
                card.value = 10;

                break;
        }
        // if you drew an ace prompts you to choose a walue for the Ace
        if (card.facecard == 'A' && !isDealer) {
            System.out.println("congrats its an ace do you want it to be 1 or 11 ");
            card.value = input.nextInt();
            while (card.value != 11 && card.value != 1) {
                System.out.println("It has to be 1 or 11 please choose again ");
                card.value = input.nextInt();
            }
        }
        return card.facecard;

    }

    // method to check the game
    public void checkgame(Hand playerh, Hand dealerh) {
        if (playerh.totalScore == dealerh.totalScore) {
            System.out.println("Push! You tie with the dealer!");
            player.addMoney(BetAmmount);
            System.out.println("you now have " + player.getMoney());
        } else if (playerh.totalScore == blackjack && dealerh.totalScore != blackjack) {
            System.out.println("Blackjack! You win!");
            player.addMoney(BetAmmount * 3);
            System.out.println("you now have " + player.getMoney());
        } else if (playerh.totalScore > blackjack) {
            System.out.println("Bust! You lose!");
            System.out.println("you now have " + player.getMoney());
        } else if (dealerh.totalScore > blackjack) {
            System.out.println("Dealer busts! You win!");
            player.addMoney(BetAmmount * 2);
            System.out.println("you now have " + player.getMoney());
        } else if (playerh.totalScore > dealerh.totalScore) {
            System.out.println("You win!");
            player.addMoney(BetAmmount * 2);
            System.out.println("you now have " + player.getMoney());
        } else if (playerh.totalScore < dealerh.totalScore) {
            System.out.println("You lose!");
            System.out.println("you now have " + player.getMoney());
        }
        // prints out the dealers hand
        System.out.println("dealers cards ");
        for (int i = 0; i <= dealerhand.handSize; i++) {
            if (dealerhand.cards.get(i).isFaceCard()) {
                System.out.print(dealerhand.cards.get(i).facecard + " ");
            } else {
                System.out.print(dealerhand.cards.get(i).value + " ");
            }
        }
    }

    // method to run the game
    public void rungame(Hand playerhand, Hand dealerhand) {
        // prompt user for money and bet
        if (player.getMoney() < 5) {
            System.out.println("you dont have enough chips time too cash out.");
            return;
        }
        System.out.println("what is your bet minimum is 5 chips max is 500 chips?");
        BetAmmount = input.nextInt();
        while (!player.checkBet(BetAmmount) || BetAmmount < 5 || BetAmmount > 500) {
            BetAmmount = input.nextInt();
        }
        player.subtractMoney(BetAmmount); // draws initial hands for player and dealer
        drawacard(playerhand, false);
        drawacard(playerhand, false);
        drawacard(dealerhand, true);
        drawacard(dealerhand, true);
        // whie loop to prompt the user to hit or stay anything but h or H resaults in a
        // stay
        while (playerhand.totalScore < blackjack && dealerhand.totalScore < blackjack) {
            System.out.println("Would you like to hit (h) or stay (s)");
            choice = input.next().charAt(0);
            if (choice == 'h' || choice == 'H') {
                drawacard(playerhand, false);

            } else {
                break;
            }
        }
        // while loop to draw dealer cards as long as dealerhand.totalScore is below 16
        while (dealerhand.totalScore < 16) {
            drawacard(dealerhand, true);
        }
        // calls the checkgame method to end the game
        checkgame(playerhand, dealerhand);

    }

    // create Scanner and Random object named input and rand
    Scanner input = new Scanner(System.in);
    Random rand = new Random();
    // declares playerhand and dealerhand objects of the Hand class
    Hand playerhand = new Hand();
    Hand dealerhand = new Hand();
    Deck deck = new Deck();
    // declare player variables
    int BetAmmount;
    Player player;
    int cardsDisplayed;
    // declare char variable for choice
    char choice;
    char playAgain;

    // declare final int variables for blackjack, Ace and facecard values
    final int blackjack = 21;
    final int ACE = 1;
    final int JACK = 11;
    final int QUEEN = 12;
    final int KING = 13;
    // declare booleans to draw a card game over and if your the dealer
    boolean drawACard = true, isDealer = false;

    // constructor for BlackJack class
    public BlackJack(Player Player) {
        player = Player;
        do {
            playerhand.resetHand();
            dealerhand.resetHand();
            if (player.getMoney() < 5) {
                break;
            }
            rungame(playerhand, dealerhand);
            System.out.println("Do you want to play again? yes (Y) no (N)");
            playAgain = input.next().charAt(0);
            while (playAgain != 'y' && playAgain != 'Y' && playAgain != 'n' && playAgain != 'N') {
                System.out.println("plese enter a valid input yes (Y) no (N)");
                playAgain = input.next().charAt(0);
            }
        } while (playAgain == 'y' || playAgain == 'Y');
    }
}

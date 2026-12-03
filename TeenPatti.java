import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class TeenPatti {
    Scanner input = new Scanner(System.in);
    int anteBetAmmount;
    int playBetAmmount;
    Deck deck = new Deck();
    Hand playerhand = new Hand();
    Hand dealerhand = new Hand();
    Player player;
    boolean choice;
    char playAgain;
    char foldOrPlay;
// Hand class that holds an Array of cards
    class Hand {
        ArrayList<Card> cards = new ArrayList<Card>();
        // handsize starts at -1 because Arrays start at 0
        int handSize = -1;
        int max = 0;
        int middle = 0;
        int low = 0;
        boolean isPureSequence = false, isTrio = false, isSequence = false, isColor = false, isPair = false,
                isHighCard = false;

        // initializes addCardToHand method inside the Hand class to add cards to the
        // Arrays add to the hands total score and increment handsize
        public void addCardToHand(Card card) {
            cards.add(card);
        }

        public void resetHand() {
            cards.clear();
            handSize = -1;
            max = 0;
            middle = 0;
            low = 0;
            isPureSequence = false;
             isTrio = false;
              isSequence = false;
               isColor = false;
                isPair = false;
                isHighCard = false;

        }
    }
// method to draw cards to hands
    public void drawcards(Hand hand, boolean isDealer) {
        for (int i = 0; i < 3; i++) {
            Card card = deck.drawAcard();
            hand.addCardToHand(card);
            if (!isDealer) {
                System.out.println("you pulled a " + hand.cards.get(i).value + " of " + hand.cards.get(i).suite);
            }
            hand.handSize ++; 
        }
    }
// method to run the game
    public void runGame(Player player) {
        this.player = player;
    do {
    if (player.getMoney() < 10) {
        System.out.println("you dont have enough chips time too cash out");
        return;
    }
    System.out.println(
            "What do you want to set the ante too minimum is 5 chips max is 500 chips. Keep in mind you need 2X your Ante bet in chips too play ");
    anteBetAmmount = input.nextInt();
    while (anteBetAmmount < 5 || anteBetAmmount > 500 || player.getMoney() < anteBetAmmount * 2) {
    System.out.println("Please enter a valid Ante bet (5–500, and at most half your chips):");
    anteBetAmmount = input.nextInt();
}{
        System.out.println("please enter a valid Ante bet");
        anteBetAmmount = input.nextInt();
    }
    player.subtractMoney(anteBetAmmount);
    drawcards(playerhand, false);
    for (int i = 0; i<3; i++){
        if (playerhand.cards.get(i).value == 1){
        playerhand.cards.get(i).value = 14;
        }
    }
    drawcards(dealerhand, true);
    for (int i = 0; i<3; i++){
        if (dealerhand.cards.get(i).value == 1){
        dealerhand.cards.get(i).value = 14;
        }
    }
    System.out.println("do you want to fold or play fold (F or f) play(P or p)");
    foldOrPlay = input.next().charAt(0);
    while (foldOrPlay != 'f' && foldOrPlay != 'F' && foldOrPlay != 'p'
            && foldOrPlay != 'P') {
        System.out.println("Please enter a valid input to fold input f or F to play input p or P");
        foldOrPlay = input.next().charAt(0);
    }

    if (foldOrPlay == 'f' || foldOrPlay== 'F') {
        System.out.println(
                "You now have" + player.getMoney() + " chips.");
    } else {
        System.out.println("You chose too play the hand Play bet is the same as your Ante bet");
        playBetAmmount = anteBetAmmount;
        player.subtractMoney(playBetAmmount);
        System.out.println("the dealers cards are " + dealerhand.cards.get(0).value + " of " + dealerhand.cards.get(0).suite + ", " + dealerhand.cards.get(1).value + " of " + dealerhand.cards.get(1).suite + ", " + dealerhand.cards.get(2).value + " of " + dealerhand.cards.get(2).suite);
        checkgame(playerhand, dealerhand);
    } 
    System.out.println("Do you want too play another hand. (Y) yes (N) no");
    playAgain = input.next().charAt(0);
    while (playAgain != 'y' && playAgain != 'Y' && playAgain != 'n' && playAgain != 'N'){
        System.out.println("please enter a valid input. (Y) yes (N) no");
    playAgain = input.next().charAt(0);
    }
    if (playAgain == 'y' || playAgain == 'Y'){
        playerhand.resetHand();
        dealerhand.resetHand();
    }
} while (playAgain =='y' || playAgain =='Y'); 
}
// method to check the resault of the game    
public void checkgame(Hand pHand, Hand dHand) {
        checkHands(pHand);
        checkHands(dHand);
        if (dHand.isHighCard && dHand.cards.get(0).value < 12 && dHand.isHighCard && dHand.cards.get(1).value < 12
                && dHand.isHighCard && dHand.cards.get(2).value < 12) {
            player.addMoney(anteBetAmmount * 2);
            player.addMoney(playBetAmmount);
            System.out.println("Dealer did not qualify you won the Ante bet the Play bet Pushed. You now have "
                    + player.getMoney());
        } else if (pHand.isPureSequence && !dHand.isPureSequence) {
            handWins(player);
        } else if (pHand.isPureSequence && dHand.isPureSequence) {
            findMaxCard(dHand);
            findMaxCard(pHand);
            if (dHand.max < pHand.max) {
                handWins(player);
            } else if (dHand.max > pHand.max) {
                handloses();
            } else {
                handTies(player);
            }
        } else if (!pHand.isPureSequence && dHand.isPureSequence) {
            handloses();
        } else if (pHand.isTrio && !dHand.isTrio) {
            handWins(player);
        } else if (!pHand.isTrio && dHand.isTrio) {
            System.out.println("Dealer qualified but you lost the Ante bet and the Play bet You now have "
                    + player.getMoney());
        } else if (pHand.isTrio && dHand.isTrio){
            findMaxCard(dHand);
            findMaxCard(pHand);
            if (dHand.max < pHand.max) {
                handWins(player);
            } else if (dHand.max > pHand.max) {
                handloses();
            } else {
                handTies(player);
            }
        }
        else if (pHand.isSequence && !dHand.isSequence) {
            handWins(player);
        } else if (!pHand.isSequence && dHand.isSequence) {
            handloses();
        } else if (pHand.isSequence && dHand.isSequence) {
           findMaxCard(dHand);
            findMaxCard(pHand);
            if (dHand.max < pHand.max) {
                handWins(player);
            } else if (dHand.max > pHand.max) {
                handloses();
            } else {
                handTies(player);
            }
        } else if (pHand.isColor && !dHand.isColor) {
            handWins(player);
        } else if (!pHand.isColor && dHand.isColor) {
            handloses();
        } else if (pHand.isColor && dHand.isColor) {
            findMaxCard(pHand);
            findMaxCard(dHand);
            if (pHand.max > dHand.max) {
                handWins(player);
            } else if (pHand.max == dHand.max) {
                findMiddleCard(dHand);
                findMiddleCard(pHand);
                if (pHand.middle > dHand.middle) {
                    handWins(player);
                } else if (pHand.middle == dHand.middle) {
                    if (pHand.low > dHand.low) {
                        handWins(player);
                    } else if (dHand.low == pHand.low) {
                        handTies(player);
                    } else {
                        handloses();
                    }
                } else {
                    handloses();
                }
            } else {
                handloses();
            }
        } else if (pHand.isPair && !dHand.isPair){
            handWins(player);
        } else if (!pHand.isPair && dHand.isPair){
           handloses();
          } else if (pHand.isPair && dHand.isPair) {
            if (pHand.middle > dHand.middle) {
                handWins(player);
            } else if (pHand.middle < dHand.middle) {
                handloses();
            } else {
                int pSum = pHand.low + pHand.middle + pHand.max;
                int dSum = dHand.low + dHand.middle + dHand.max;
                if (pSum > dSum) {
                    handWins(player);
                } else if (pSum < dSum) {
                    handloses();
                } else {
                    handTies(player);
                }
            }
        } else if (!pHand.isHighCard && dHand.isHighCard) {
            handWins(player);
        }
        else if (pHand.isHighCard && !dHand.isHighCard){
            handloses();
        } else {
            findMaxCard(pHand);
            findMaxCard(dHand);
            if (pHand.max > dHand.max) {
                handWins(player);
            } else if (pHand.max == dHand.max) {
                findMiddleCard(dHand);
                findMiddleCard(pHand);
                if (pHand.middle > dHand.middle) {
                    handWins(player);
                } else if (pHand.middle == dHand.middle) {
                    if (pHand.low > dHand.low) {
                        handWins(player);
                    } else if (dHand.low == pHand.low) {
                        handTies(player);
                    } else {
                        handloses();
                    }
                } else{
                    handloses();
                }
            } else {
                handloses();
            }
        }
    }
// method to find the max card in a hand
    public void findMaxCard(Hand hand) {
        for (int i = 0; i <= hand.handSize; i++) {
            if (hand.cards.get(i).value > hand.max) {
                hand.max = hand.cards.get(i).value;
            }
        }
    }
// method to find the min card in a hand
    public void findMinCard(Hand hand) {
        hand.low = hand.cards.get(0).value;
        for (int i = 0; i <= hand.handSize; i++) {
            if (hand.cards.get(i).value < hand.low) {
                hand.low = hand.cards.get(i).value;
            }
        }
    }
// method to find the middle card in a hand
    public void findMiddleCard(Hand hand) {
    findMaxCard(hand);
    findMinCard(hand);
    int sum = hand.cards.get(0).value + hand.cards.get(1).value + hand.cards.get(2).value;
    hand.middle = sum - hand.max - hand.low;
}
// method to execute if hand Wins
    public void handWins(Player player) {
        player.addMoney(anteBetAmmount * 2);
        player.addMoney(playBetAmmount * 2);
        System.out.println(
                "Dealer qualified and you won the Ante bet and the Play bet You now have " + player.getMoney());
    }
// method to execute if hand ties
    public void handTies(Player player) {
        player.addMoney(anteBetAmmount);
        player.addMoney(playBetAmmount);
        System.out.println(
                "Dealer qualified but you tied both bets pushed " + player.getMoney());
    }
// method to execute if hand loses
    public void handloses() {
        System.out.println("Dealer qualified but you lost the Ante bet and the Play bet You now have "
                + player.getMoney());
    }
// method assign hand type too hands Pure Sequence, Sequence, Trio, color, pair, highcard.
    public void checkHands(Hand hand) {
        findMiddleCard(hand);
        if ((hand.low+1 == hand.middle
                && hand.middle+1 == hand.max
                || (hand.low == 2 && hand.middle == 3 && hand.max == 14))
                && hand.cards.get(0).suite == hand.cards.get(1).suite
                && hand.cards.get(0).suite == hand.cards.get(2).suite) {
            hand.isPureSequence = true;
        } else if (hand.cards.get(0).value == hand.cards.get(1).value
                && hand.cards.get(0).value == hand.cards.get(2).value) {
            hand.isTrio = true;
        } else if (hand.low+1 == hand.middle
                && hand.middle+1 == hand.max || (hand.low == 2 && hand.middle == 3 && hand.max == 14)) {
            hand.isSequence = true;
        } else if (hand.cards.get(0).suite == hand.cards.get(1).suite
                && hand.cards.get(0).suite == hand.cards.get(2).suite) {
            hand.isColor = true;
        } else if (hand.low == hand.middle
                || hand.max == hand.middle) {
            hand.isPair = true;
        } else {
            hand.isHighCard = true;
        }
    }

    public TeenPatti(Player player) {
        runGame(player);
    }
}
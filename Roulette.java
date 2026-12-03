
// imports java clases
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;

public class Roulette {
    // initializes all of the variables
    ArrayList<pockets> wheelslots = new ArrayList<pockets>();
    rouletteWheel wheel = new rouletteWheel(wheelslots);
    Scanner input = new Scanner(System.in);
    RouletteTable table = new RouletteTable();
    Random rand = new Random();
    Player player;
    ArrayList<Bet> playerBets = new ArrayList<>();
    int pocketHit;
    boolean placingBets = true;
    char choice;
    char playAgain;
    public final int BET_TYPE_STRAIGHT_UP = 1;

    // initializes the pockets class to store the color and number of each pocket
    class pockets {
        char color;
        int number;

        public pockets(int pocketNumber) {
            number = pocketNumber;
            if (number == 0) {
                color = 'g';
            } else if (number <= 10 && number > 0 || number <= 28 && number > 18) {
                if (number % 2 == 1) {
                    color = 'r';
                } else {
                    color = 'b';

                }
            } else {
                if (number % 2 == 0) {
                    color = 'r';
                } else {
                    color = 'b';
                }
            }
        }
    }

    // initializes rouletteWheel class that makes a roulletteWheel array of pocket
    // objects
    class rouletteWheel {

        // Constructor to create the wheel
        public rouletteWheel(ArrayList<pockets> wheel) {
            for (int i = 0; i <= 36; i++) {
                pockets pocket = new pockets(i);
                wheel.add(pocket);
            }
        }

        // method to spin the wheel
        public pockets spinwheel() {

            pocketHit = rand.nextInt(37);
            return wheelslots.get(pocketHit);
        }
    }

    // RouletteTable class to hold table array
    class RouletteTable {
        int[][] table = {
                new int[12],
                new int[13],
                new int[12]
        };

        // constructor class for roullette table
        public RouletteTable() {
            table[1][0] = 0;
            for (int i = 0; i < 12; i++) {
                int base = i + 1;
                table[0][i] = base * 3;
                table[1][i + 1] = base * 2 + i;
                table[2][i] = 1 + i * 3;
            }
        }

        // method to print out the roullete table
        public void print() {
            for (int row = 0; row < 3; row++) {
                if (row != 1) {
                    System.out.print("   ");
                }
                for (int col = 0; col < table[row].length; col++) {
                    System.out.printf("%3d", table[row][col]);
                }
                System.out.println();
            }
        }
    }

    // class that holds player bets
    class Bet {
        int betType;
        int betAmount;
        char betColor;

        int firstNumber;
        int secondNumber;
        int thirdNumber;
        int fourthNumber;

        public Bet(int type, int amount) {
            betType = type;
            betAmount = amount;

        }
    }

    // method to let the player place bets
    public Bet placeBets(Player player) {
        int betType;
        int betAmmount;
        int firstNumberBet, secondNumberBet, thirdNumberBet;

        System.out.println(
                "what type of bet do you want to make? 1-Straight Up(single number bet) 2-split 3-street 4-corner 5-basket 6-trio 7-six line 8-column 9-dozen 10-red-black 11-even or odd 12-high or low(");
        betType = input.nextInt();
        while (betType > 12 || betType <= 0) {
            System.out.println("please pick a valid number 1 - 12");
            betType = input.nextInt();
        }
        System.out.println(
                "how much do you want too bet minimum is 5 chips max is 500 chips");
        betAmmount = input.nextInt();

        while (!player.checkBet(betAmmount) || betAmmount < 5 || betAmmount > 500) {
            betAmmount = input.nextInt();
        }

        player.subtractMoney(betAmmount);
        Bet newBet = new Bet(betType, betAmmount);
        System.out.println(player.getMoney());

        switch (betType) {
            case BET_TYPE_STRAIGHT_UP:
                table.print();
                System.out.println("you chose to make a Sraight up please input where to put your chips (0 - 36)");
                firstNumberBet = input.nextInt();
                while (firstNumberBet < 0 || firstNumberBet > 36) {
                    System.out.println(
                            "you chose to make a Sraight up please input A VALID place to put your chips (0 - 36)");
                    firstNumberBet = input.nextInt();
                }
                newBet.firstNumber = firstNumberBet;
                break;
            case 2:
                table.print();
                System.out.println(
                        "you chose to make a Split bet input 2 numbers next to eachother to place your chips");
                firstNumberBet = input.nextInt();
                secondNumberBet = input.nextInt();
                while (firstNumberBet < 0 || firstNumberBet > 36) {
                    System.out.println("please input a valid first number (0 - 36)");
                    firstNumberBet = input.nextInt();
                }
                if ((firstNumberBet == 0 || secondNumberBet == 0) && (firstNumberBet == 2 || secondNumberBet == 2
                        || firstNumberBet == 1 || secondNumberBet == 1 || firstNumberBet == 3 || secondNumberBet == 3)
                        && firstNumberBet != secondNumberBet) {
                    newBet.firstNumber = firstNumberBet;
                    newBet.secondNumber = secondNumberBet;
                    break;
                } else {
                    while ((firstNumberBet + 1 != secondNumberBet) && (firstNumberBet - 1 != secondNumberBet)
                            && (firstNumberBet + 3 != secondNumberBet) && (firstNumberBet - 3 != secondNumberBet)
                            || (firstNumberBet + 1 == secondNumberBet && firstNumberBet % 3 == 0)
                            || (firstNumberBet - 1 == secondNumberBet && secondNumberBet % 3 == 0)
                            || (secondNumberBet < 0 || secondNumberBet > 36) || (firstNumberBet == secondNumberBet)) {
                        System.out.println("please input a valid second number must be next too first number");
                        secondNumberBet = input.nextInt();
                    }
                }
                newBet.firstNumber = firstNumberBet;
                newBet.secondNumber = secondNumberBet;
                break;
            case 3:
                table.print();
                System.out.println(
                        "you chose to make a Street bet input which line to place your chips on to place your chips (any number in the bottom row)");
                firstNumberBet = input.nextInt();
                while (firstNumberBet % 3 != 1 || firstNumberBet > 36 || firstNumberBet < 1) {
                    System.out.println("please input a valid number in the bottom row");
                    firstNumberBet = input.nextInt();
                }
                newBet.firstNumber = firstNumberBet;
                break;
            case 4:
                table.print();
                System.out.println(
                        "you chose to make a corner bet input which number should be the bottom left corner E.G (2) would be 2,3,5,6");
                firstNumberBet = input.nextInt();
                while (firstNumberBet % 3 == 0 || firstNumberBet > 32 || firstNumberBet < 1) {
                    System.out.println(
                            "you chose to make a corner bet input a VALID number it should be the bottom left corner E.G (2) would be 2,3,5,6");
                    firstNumberBet = input.nextInt();
                }
                newBet.firstNumber = firstNumberBet;
                newBet.secondNumber = firstNumberBet + 1;
                newBet.thirdNumber = firstNumberBet + 3;
                newBet.fourthNumber = firstNumberBet + 4;
                break;
            case 5:
                table.print();
                System.out.println("you chose to make a basket bet no need to input.");
                newBet.firstNumber = 0;
                newBet.secondNumber = 1;
                newBet.thirdNumber = 2;
                newBet.fourthNumber = 3;
                break;
            case 6:
                System.out.println(
                        "you chose to make a trio bet input 2 consecutive numbers next too 0");
                firstNumberBet = 0;
                secondNumberBet = input.nextInt();
                thirdNumberBet = input.nextInt();
                while (secondNumberBet > 3 || thirdNumberBet > 3 || secondNumberBet < 1 || thirdNumberBet < 1
                        || secondNumberBet == thirdNumberBet
                        || (secondNumberBet + 1 != thirdNumberBet && secondNumberBet - 1 != thirdNumberBet)) {
                    System.out.println(
                            "you chose to make a trio bet input two VALID consecutive numbers next too 0");
                    secondNumberBet = input.nextInt();
                    thirdNumberBet = input.nextInt();
                }
                newBet.firstNumber = 0;
                newBet.secondNumber = secondNumberBet;
                newBet.thirdNumber = thirdNumberBet;
                break;
            case 7:
                table.print();
                System.out.println(
                        "you chose to make a six line bet input 2 consecutive rows to bet on that arent row 0");
                firstNumberBet = input.nextInt();
                secondNumberBet = input.nextInt();
                while ((firstNumberBet + 3 != secondNumberBet && firstNumberBet - 3 != secondNumberBet)
        || firstNumberBet % 3 != 1 || secondNumberBet % 3 != 1
        || firstNumberBet > 34 || secondNumberBet > 34
        || firstNumberBet < 1 || secondNumberBet < 1) {
                    System.out.println("You made a Six line bet please input two consecutive rows EG (1-4) or (31-34");
                    firstNumberBet = input.nextInt();
                    secondNumberBet = input.nextInt();
                }
                newBet.firstNumber = firstNumberBet;
                newBet.secondNumber = secondNumberBet;

                break;
            case 8:
                table.print();
                System.out.println(
                        "you chose to make a column bet input where to put your chips please input a column to put your chips on 1-3");
                firstNumberBet = input.nextInt();
                while ((firstNumberBet > 3 || firstNumberBet < 1) && pocketHit != 0) {
                    System.out.println("please inpt a valid column 1 - 3");
                    firstNumberBet = input.nextInt();
                }
                newBet.firstNumber = firstNumberBet;
                break;
            case 9:
                table.print();
                System.out.println(
                        "you chose to make a dozen bet input which dozen you want too bet on (1) 1-12 (2) 13-24 (3) 25-36");
                firstNumberBet = input.nextInt();
                while (firstNumberBet > 3 || firstNumberBet < 1) {
                    System.out.println("please inpt a dozen (1) 1-12 (2) 13-24 (3) 25-36");
                    firstNumberBet = input.nextInt();
                }
                newBet.firstNumber = firstNumberBet;
                break;
            case 10:
                table.print();
                System.out.println(
                        "you chose to make a black or red bet input which color to put your chips on 1 = Black 2 = Red");
                firstNumberBet = input.nextInt();
                while (firstNumberBet > 2 || firstNumberBet < 1) {
                    System.out.println("please input a Valid color input (1) Black (2) Red");
                    firstNumberBet = input.nextInt();
                }
                if (firstNumberBet == 1) {
                    newBet.betColor = 'b';
                } else {
                    newBet.betColor = 'r';
                }
                break;
            case 11:
                table.print();
                System.out.println(
                        "you chose to make a even or odd bet input which case you want to put your chips on 0 (even) or 1 (odd)");
                firstNumberBet = input.nextInt();
                while (firstNumberBet != 1 && firstNumberBet != 0) {
                    System.out.println("Please input a valid Odd/Even input: (0) even or (1) odd");
                    firstNumberBet = input.nextInt();
                }
                newBet.firstNumber = firstNumberBet;
                break;
            case 12:
                table.print();
                System.out.println(
                        "you chose to make a high or low bet input where to put your chips (1) 1-18 (2) 19-36");
                firstNumberBet = input.nextInt();
                while (firstNumberBet > 2 || firstNumberBet < 1) {
                    System.out.println("please input a Valid high-low input (1) 1-18 (2) 19-36");
                    firstNumberBet = input.nextInt();
                }
                newBet.firstNumber = firstNumberBet;
                break;
        }
        return newBet;
    }

    // method to check player bets
    public void checkPlayerBets() {
        for (int i = 0; i < playerBets.size(); i++) {

            switch (playerBets.get(i).betType) {
                case BET_TYPE_STRAIGHT_UP:
                    if (playerBets.get(i).firstNumber == pocketHit) {
                        player.addMoney(playerBets.get(i).betAmount * 36);
                        System.out.println(
                                "congrats your " + (i + 1) + " bet won it was a Straight up bet your new total is "
                                        + player.getMoney() + ".");
                    } else {
                        System.out.println(
                                "Sadly your " + (i + 1) + " bet lost it was a Straight up bet your new total is "
                                        + player.getMoney() + ".");
                    }
                    break;
                case 2:
                    if (playerBets.get(i).firstNumber == pocketHit || playerBets.get(i).secondNumber == pocketHit) {
                        player.addMoney(playerBets.get(i).betAmount * 18);
                        System.out.println("congrats your " + (i + 1) + " bet won it was a split bet your new total is "
                                + player.getMoney() + ".");
                    } else {
                        System.out.println("Sadly your " + (i + 1) + " bet lost it was a Split bet your new total is "
                                + player.getMoney() + ".");
                    }
                    break;
                case 3:
                    if (playerBets.get(i).firstNumber == pocketHit || playerBets.get(i).firstNumber + 1 == pocketHit
                            || playerBets.get(i).firstNumber + 2 == pocketHit) {
                        player.addMoney(playerBets.get(i).betAmount * 12);
                        System.out.println("congrats your " + (i +1) + " bet won it was a street bet your new total is "
                                + player.getMoney() + ".");
                    } else {
                        System.out.println("sadly your " + (i +1) + " bet lost it was a street bet your new total is "
                                + player.getMoney() + ".");
                    }
                    break;
                case 4:
                    if (playerBets.get(i).firstNumber == pocketHit || playerBets.get(i).firstNumber + 1 == pocketHit
                            || playerBets.get(i).firstNumber + 3 == pocketHit
                            || playerBets.get(i).firstNumber + 4 == pocketHit) {
                        player.addMoney(playerBets.get(i).betAmount * 9);
                        System.out.println("congrats your " + (i +1) + " bet won it was a corner bet your new total is "
                                + player.getMoney() + ".");
                    } else {
                        System.out.println("sadly your " + (i +1) + " bet lost it was a corner bet your new total is "
                                + player.getMoney() + ".");
                    }
                    break;
                case 5:
                    if (playerBets.get(i).firstNumber == pocketHit || playerBets.get(i).secondNumber == pocketHit
                            || playerBets.get(i).thirdNumber == pocketHit
                            || playerBets.get(i).fourthNumber == pocketHit) {
                        player.addMoney(playerBets.get(i).betAmount * 7);
                        System.out.println("congrats your " + (i +1) + " bet won it was a basket bet your new total is "
                                + player.getMoney() + ".");
                    } else {
                        System.out.println("sadly your " + (i +1) + " bet lost it was a basket bet your new total is "
                                + player.getMoney() + ".");
                    }
                    break;
                case 6:
                    if (playerBets.get(i).firstNumber == pocketHit || playerBets.get(i).secondNumber == pocketHit
                            || playerBets.get(i).thirdNumber == pocketHit) {
                        player.addMoney(playerBets.get(i).betAmount * 12);
                        System.out.println("congrats your " + (i + 1) + " bet won it was a trio bet your new total is "
                                + player.getMoney() + ".");
                    } else {
                        System.out.println("sadly your " + (i + 1) + " bet lost it was a trio bet your new total is "
                                + player.getMoney() + ".");
                    }
                    break;
                case 7:
                    if (playerBets.get(i).firstNumber == pocketHit || playerBets.get(i).firstNumber + 1 == pocketHit
                            || playerBets.get(i).firstNumber + 2 == pocketHit
                            || playerBets.get(i).secondNumber == pocketHit
                            || playerBets.get(i).secondNumber + 1 == pocketHit
                            || playerBets.get(i).secondNumber + 2 == pocketHit) {
                        player.addMoney(playerBets.get(i).betAmount * 6);
                        System.out.println(
                                "congrats your " + (i + 1) + " bet won it was a six_line bet your new total is "
                                        + player.getMoney() + ".");
                    } else {
                        System.out
                                .println("sadly your " + (i + 1) + " bet lost it was a six_line bet your new total is "
                                        + player.getMoney() + ".");
                    }
                    break;
                case 8:
                    if ((pocketHit % 3 == playerBets.get(i).firstNumber)
                            || (pocketHit % 3 == 0 && playerBets.get(i).firstNumber == 3) && pocketHit != 0) {
                        player.addMoney(playerBets.get(i).betAmount * 3);
                        System.out
                                .println("congrats your " + (i + 1) + " bet won it was a column bet your new total is "
                                        + player.getMoney() + ".");
                    } else {
                        System.out.println("sadly your " + (i + 1) + " bet lost it was a column bet your new total is "
                                + player.getMoney() + ".");
                    }
                    break;
                case 9:
                    if (((double) pocketHit / 12 <= playerBets.get(i).firstNumber
                            && (double) pocketHit / 12 >= playerBets.get(i).firstNumber - 1) && pocketHit != 0) {
                        player.addMoney(playerBets.get(i).betAmount * 3);
                        System.out.println("congrats your " + (i +1) + " bet won it was a dozen bet your new total is "
                                + player.getMoney() + ".");
                    } else {
                        System.out.println("sadly your " + (i +1) + " bet lost it was a dozen bet your new total is "
                                + player.getMoney() + ".");
                    }
                    break;
                case 10:
                    if (playerBets.get(i).betColor == wheelslots.get(pocketHit).color) {
                        player.addMoney(playerBets.get(i).betAmount * 2);
                        System.out.println(
                                "congrats your " + (i + 1) + " bet won it was a red/black bet your new total is "
                                        + player.getMoney() + ".");
                    } else {
                        System.out
                                .println("sadly your " + (i + 1) + " bet lost it was a red/black bet your new total is "
                                        + player.getMoney() + ".");
                    }
                    break;
                case 11:
                    if ((pocketHit % 2 == playerBets.get(i).firstNumber) && pocketHit != 0) {
                        player.addMoney(playerBets.get(i).betAmount * 2);
                        System.out.println(
                                "congrats your " + (i + 1) + " bet won it was a even/odd bet your new total is "
                                        + player.getMoney() + ".");
                    } else {
                        System.out
                                .println("sadly your " + (i + 1) + " bet lost it was a even/odd bet your new total is "
                                        + player.getMoney() + ".");
                    }
                    break;
                case 12:
                    if (((double) pocketHit / 18 <= playerBets.get(i).firstNumber
                            && (double) pocketHit / 18 > playerBets.get(i).firstNumber - 1) && pocketHit != 0) {
                        player.addMoney(playerBets.get(i).betAmount * 2);
                        System.out.println(
                                "congrats your " + (i + 1) + " bet won it was a high-low bet your new total is "
                                        + player.getMoney() + ".");
                    } else {
                        System.out
                                .println("sadly your " + (i + 1) + " bet lost it was a high-low bet your new total is "
                                        + player.getMoney() + ".");
                    }
                    break;
            }
        }
    }

    // constructor method for roullete class to run the game
    public Roulette(Player player) {
        do {
            if (player.getMoney() < 5) {
                System.out.println("you cant afford any games time to cash out");
                return;
            }
            playerBets.clear();
            placingBets = true;
            this.player = player;
            while (placingBets) {
                playerBets.add(placeBets(player));
                System.out.println("Are you done making bets? Y for yes N for no");
                choice = input.next().charAt(0);
                if (choice == 'Y' || choice == 'y') {
                    placingBets = false;
                }
            }
            pockets result = wheel.spinwheel();
            checkPlayerBets();
            System.out.println("Do you want to play again? yes (Y) no (N)");
            playAgain = input.next().charAt(0);
            while (playAgain != 'y' && playAgain != 'Y' && playAgain != 'n' && playAgain != 'N') {
                System.out.println("plese enter a valid input yes (Y) no (N)");
                playAgain = input.next().charAt(0);
            }
        } while (playAgain == 'y' || playAgain == 'Y');
    }
}

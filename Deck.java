import java.util.ArrayList;
import java.util.Collections;
 public class Deck {
        ArrayList<Card> cards = new ArrayList<>();
        public void grabNewDeck() {
            cards.clear();
            for (Card.Suite currentSuite : Card.Suite.values()) {
                for (int currentCardValue = 0; currentCardValue <= 12; currentCardValue++) {
                    Card card = new Card(currentSuite, currentCardValue + 1);
                    cards.add(card);
                }
            }
            shuffle();
        }

        // Draw
        // Removes first card from array and returns it
        public Card drawAcard() {
            if (cards.isEmpty()) {
                grabNewDeck();
            }
            return cards.removeFirst();
        }

        public void shuffle() {
            Collections.shuffle(cards);
        }
    }
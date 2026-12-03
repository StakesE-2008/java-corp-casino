
class Card {
    enum Suite {
        CLUBS,
        DIAMONDS,
        HEARTS,
        SPADES
    }
    final int ACE = 1;
    final int JACK = 11;
    final int QUEEN = 12;
    final int KING = 13;
        Suite suite;
        int value;
        char facecard;

        public Card(Suite newSuite, int newValue) {
            suite = newSuite;
            value = newValue;
            switch (value) {
                case ACE:
                    facecard = 'A';
                    break;
                case JACK:
                    facecard = 'J';
                    break;
                case QUEEN:
                    facecard = 'Q';
                    break;
                case KING:
                    facecard = 'K';
                    break;
            }
        }

        public boolean isFaceCard() {
            return facecard == 'A' || facecard == 'J' || facecard == 'Q' || facecard == 'K';
        }
    }
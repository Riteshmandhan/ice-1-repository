/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ice;

/**
 *
 * @author dancye
 * @modifier Ritesh Mandhan
 */
public class CardTrick{
    
    public static void main(String[] args)
    {
        Card[] magicHand = new Card[7];
        
        for (int i=0; i<magicHand.length; i++)
        {
            Card c = new Card();

            c.setValue((int)(Math.random() * 13) + 1);

            c.setSuit(Card.SUITS[(int)(Math.random() * 4)]);

            magicHand[i] = c;
        }
        
        //insert code to ask the user for Card value and suit, create their card
        java.util.Scanner input = new java.util.Scanner(System.in);

        System.out.println("Enter card value (1-13): ");
        int value = input.nextInt();

        System.out.println("Enter suit (Hearts, Diamonds, Spades, Clubs): ");
        String suit = input.next();

        Card userCard = new Card();
        userCard.setValue(value);
        userCard.setSuit(suit);

        // and search magicHand here
        boolean found = false;

        for(int i=0; i<magicHand.length; i++)
        {
            if(magicHand[i].getValue() == userCard.getValue() &&
               magicHand[i].getSuit().equalsIgnoreCase(userCard.getSuit()))
            {
                found = true;
            }
        }

        //Then report the result here
        if(found)
        {
            System.out.println("Your card was found!");
        }
        else
        {
            System.out.println("Your card was NOT found!");
        }
    }
    
}
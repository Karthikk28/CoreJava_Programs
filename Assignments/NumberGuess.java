package Assignments;

import java.util.*;

public class NumberGuess {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); Random rand = new Random();
        String play; 
        do {
            int num = rand.nextInt(100) + 1, tries = 0, guess = 0;
            System.out.println("Guess a number 1-100 (10 attempts):");
            while (tries < 10) {
                guess = sc.nextInt(); tries++;
                if (guess == num) {
                    System.out.println("Correct! Attempts: " + tries); 
                    break;
                } else if (guess > num) System.out.println("Too High");
                else System.out.println("Too Low");
            }
            if (guess != num) System.out.println("Sorry, number was: " + num);
            System.out.print("Play again (y/n)? "); play = sc.next();
        } while(play.equals("y"));
    }
}

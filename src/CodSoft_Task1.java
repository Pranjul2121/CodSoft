import java.util.Scanner;
import java.util.Random;

class Game {
    private int userInput;
    private int randomnumber;
    private int noOfGuesses=0;

    Game() {
        Random random = new Random();
        randomnumber = random.nextInt(100) + 1;
    }

    int getNoOfGuesses() {
        return noOfGuesses;
    }

    void setNoOfGuesses(int guesses) {
        this.noOfGuesses = guesses;
    }

    void takeUserInput() {
        System.out.println("Enter your guess (1-100):");
        Scanner sc = new Scanner(System.in);
        this.userInput = sc.nextInt();

    }

    boolean isCorrectNumber() {
        noOfGuesses++;
        if (userInput == randomnumber) {
            System.out.println("🎉 Correct! You guessed the number in " + noOfGuesses + " attempts." + "It was " + randomnumber + " Brilliant BABYY");
            return true;
        } else if (userInput < randomnumber) {
            System.out.println("Too low!");
        } else {
            System.out.println("Too high!");
        }
        return false;
    }
}

public class CodSoft_Task1 {
    public static void main(String[] args) {

        Game g = new Game();
        boolean b = false;
        while (!b) {
            g.takeUserInput();
            b = g.isCorrectNumber();
        }


    }
}

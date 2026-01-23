import java.util.Scanner;

public class ChooseDifficulty {
    private static final Scanner sc = new Scanner(System.in);

    public static int randomNumber(){
        return (int) (Math.random() * 100) + 1;
    }

    public static void playGame(int guesses, String difficultyName){
        int target = randomNumber();
        System.out.println("Great! You have selected the " + difficultyName + " difficulty level.");
        System.out.println("Let's start the game!");

        for(int i = 1; i <= guesses; i++){
            System.out.print("Enter your guess: ");
            int input = sc.nextInt();
            if(input == target){
                System.out.println("Congratulations! You guessed the correct number in " + i + " attempts");
                return;
            }else if (input < target) {
                System.out.println("Incorrect! The number is greater than " + input + ".");
            } else {
                System.out.println("Incorrect! The number is less than " + input + ".");
            }

        }

        System.out.println("Sorry! You've used all your guesses. The number was " + target + ".");
    }

    public static void easyChoose(){
        playGame(10, "Easy");
    }

    public static void mediumChoose(){
        playGame(5, "Medium");
    }

    public static void hardChoose(){
        playGame(3, "Hard");
    }
}

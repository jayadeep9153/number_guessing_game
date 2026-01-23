public class GameStart {
    private static final String EASY = "Easy (10 chances)";
    private static final String MEDIUM = "Medium (5 chances)";
    private static final String HARD = "Hard (3 chances)";
    private static final String EXIT = "Exit";

    public static void main(String[] args) {
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");

        Menu menu = new Menu(
                EASY,
                MEDIUM,
                HARD,
                EXIT
        );

        while(true){
            String selectedOption = menu.displayMenu();

            switch (selectedOption){
                case EASY -> ChooseDifficulty.easyChoose();
                case MEDIUM -> ChooseDifficulty.mediumChoose();
                case HARD -> ChooseDifficulty.hardChoose();
                case EXIT -> {
                    System.out.println("Thanks for playing!");
                    return;
                }
                default -> System.out.println("Unknown option selected.");
            }
        }
    }
}

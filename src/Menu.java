import java.util.*;

public class Menu {
    private List<String> options;
    private Scanner sc = new Scanner(System.in);

    Menu(String... options){
        this.options = Arrays.asList(options);
    }

    public String displayMenu(){
        System.out.println("Please select the difficulty level:");
        for(int i = 0; i < options.size(); i++){
            System.out.println((i + 1) + ". " + options.get(i));
        }
        System.out.print("Enter your choice: ");
        try{
            int choice = Integer.parseInt(sc.nextLine());
            if (choice >= 1 && choice <= options.size()) {
                return options.get(choice - 1);
            } else {
                System.out.println("Invalid option. Try again.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
        return displayMenu();
    }
}

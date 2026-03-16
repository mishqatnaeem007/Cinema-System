import java.util.Scanner;

public class Branch {

    private String branchName;
    private String city;
    private String address;
    private Screen[] screens;

    public Branch(String branchName, String city, String address, int numberOfScreens) {
        this.branchName = branchName;
        this.city = city;
        this.address = address;
        screens = new Screen[numberOfScreens];
    }

    public void addScreen(int index, Screen screen) {
        screens[index] = screen;
    }

    public String getBranchName() { return branchName; }
    public String getCity() { return city; }

    public void displayBranch() {
        System.out.println("Branch: " + branchName + " | City: " + city);
        for(int i = 0; i < screens.length; i++) {
            if(screens[i] != null) {
                System.out.print((i+1) + ". ");
                screens[i].displayScreen();
            }
        }
    }

    public Screen selectScreen() {
        Scanner input = new Scanner(System.in);
        displayBranch();
        while(true) {
            System.out.print("Select a screen (1-" + screens.length + "): ");
            int choice = input.nextInt();
            if(choice >= 1 && choice <= screens.length && screens[choice-1] != null) {
                return screens[choice-1];
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

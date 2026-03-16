import java.util.Scanner;

public class Company {

    private String companyName;
    private Branch[] branches;

    public Company(String companyName, int numberOfBranches) {
        this.companyName = companyName;
        branches = new Branch[numberOfBranches];
    }

    public void addBranch(int index, Branch branch) {
        branches[index] = branch;
    }

    public String getCompanyName() { return companyName; }

    public void displayCompany() {
        System.out.println("Company: " + companyName);
        for(int i = 0; i < branches.length; i++) {
            if(branches[i] != null) {
                System.out.print((i+1) + ". ");
                System.out.println(branches[i].getBranchName() + " (" + branches[i].getCity() + ")");
            }
        }
    }

    public Branch selectBranch() {
        Scanner input = new Scanner(System.in);
        displayCompany();
        while(true) {
            System.out.print("Select a branch (1-" + branches.length + "): ");
            int choice = input.nextInt();
            if(choice >= 1 && choice <= branches.length && branches[choice-1] != null) {
                return branches[choice-1];
            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
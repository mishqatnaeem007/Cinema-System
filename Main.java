public class Main {

    public static void main(String[] args) {

        Company company = new Company("Cinestar", 3);

        Branch branch1 = new Branch("Cinestar Lahore", "Lahore", "Civic centre", 2);
        Branch branch2 = new Branch(" Cinestar Karachi", "Karachi", " DHA Phase 8 ", 1);
        Branch branch3 = new Branch(" Cinestar Islamabad", "Islamabad", "Centaurus Mall ", 1);

        Movie movie1 = new Movie("Spider-man : No Way Home", "Action", 189, "5:00 PM");
        Movie movie2 = new Movie("IT", "Horror", 168, "9:30 PM");
        Movie movie3 = new Movie("Stranger Things Finale", "Sci-Fi", 154, "12:00 PM");

        Screen screen1 = new Screen("Screen 1", "IMAX", 5, 5);
        Screen screen2 = new Screen("Screen 2", "XD", 5, 5);
        Screen screen3 = new Screen("Screen 1", "IMAX", 5, 5);
        Screen screen4 = new Screen("Screen 1", "2D", 5, 5);

        screen1.setMovie(movie1);
        screen2.setMovie(movie2);
        screen3.setMovie(movie3);
        screen4.setMovie(movie1);

        branch1.addScreen(0, screen1);
        branch1.addScreen(1, screen2);
        branch2.addScreen(0, screen3);
        branch3.addScreen(0, screen4);

        company.addBranch(0, branch1);
        company.addBranch(1, branch2);
        company.addBranch(2, branch3);

        Branch selectedBranch = company.selectBranch();
        Screen selectedScreen = selectedBranch.selectScreen();
        selectedScreen.displaySeats();
        selectedScreen.selectSeat();

        System.out.println("\nThank you for choosing us for your good time  " + company.getCompanyName() + "!");
    }}
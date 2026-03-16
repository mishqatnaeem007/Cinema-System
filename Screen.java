import java.util.Scanner;

public class Screen {

    private String screenID;
    private String screenType;
    private Movie movie;
    private Seat[][] seats;

    public Screen(String screenID, String screenType, int rows, int cols) {
        this.screenID = screenID;
        this.screenType = screenType;

        seats = new Seat[rows][cols];
        int seatID = 1;

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                String type;
                double price;

                if(i == 0) {
                    type = "VIP";
                    price = 1600;
                } else if(i == 1 || i == 2) {
                    type = "Premium";
                    price = 1200;
                } else {
                    type = "Regular";
                    price = 700;
                }

                seats[i][j] = new Seat(seatID++, i+1, type, price);
            }
        }
    }

    public void setMovie(Movie movie) { this.movie = movie; }

    public void displaySeats() {
        System.out.println("Seat Layout (Booked= done, Available=seat ID)");
        for(int i = 0; i < seats.length; i++) {
            for(int j = 0; j < seats[i].length; j++) {
                if(seats[i][j].isBooked()) {
                    System.out.print("done ");
                } else {
                    System.out.print(seats[i][j].getSeatID() + " ");
                }
            }
            System.out.println();
        }
    }

    public void selectSeat() {
        Scanner input = new Scanner(System.in);
        while(true) {
            System.out.print("\nPlease enter seat id you wanna book: ");
            int id = input.nextInt();
            boolean found = false;

            for(int i = 0; i < seats.length; i++) {
                for(int j = 0; j < seats[i].length; j++) {
                    if(seats[i][j].getSeatID() == id) {
                        found = true;
                        if(seats[i][j].isBooked()) {
                            System.out.println("Oops, this seat is already booked. please choose another seat.");
                        } else {
                            seats[i][j].bookSeat();
                            System.out.println("\nSeat booked successfully!");
                            seats[i][j].displaySeat();
                            movie.displayMovie();
                            return;
                        }
                    }}
            }

            if(!found) {
                System.out.println("Invalid Seat ID. Try again.");
            }
        }}

    public void displayScreen() {
        System.out.println("Screen ID: " + screenID + " | Type: " + screenType);
    }
}
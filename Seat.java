public class Seat {

    private int seatID;
    private int rowNumber;
    private String seatType;
    private double price;
    private boolean booked; // track booking status

    public Seat(int seatID, int rowNumber, String seatType, double price) {
        this.seatID = seatID;
        this.rowNumber = rowNumber;
        this.seatType = seatType;
        this.price = price;
        this.booked = false;
    }

    public int getSeatID() { return seatID; }
    public boolean isBooked() { return booked; }

    public void bookSeat() { booked = true; }

    public void displaySeat() {
        String status = booked ? "Booked" : "Available";
        System.out.println("Seat ID: " + seatID +
                " | Row: " + rowNumber +
                " | Type: " + seatType +
                " | Price: " + price +
                " | Status: " + status);
    }
}

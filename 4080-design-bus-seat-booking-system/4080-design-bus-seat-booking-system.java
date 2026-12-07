class BusBooking {
    private boolean[] booked;
    private int[] cost;
    private long total = 0;
    private int count = 0;

    public BusBooking(int n) {
        booked = new boolean[(n + 1) * 4];
        cost = new int[(n + 1) * 4];
    }

    public void toggle(String seat) {
        int letter = seat.charAt(0) - 'A';              // A=0, B=1, C=2, D=3
        int row = Integer.parseInt(seat.substring(1));
        int idx = row * 4 + letter;

        if (booked[idx]) {
            // free the seat
            booked[idx] = false;
            total -= cost[idx];
            cost[idx] = 0;
            count--;
        } else {
            int c = 1;
            if (letter == 0 && booked[row * 4 + 1]) c = 3;       // A next to B
            else if (letter == 3 && booked[row * 4 + 2]) c = 3;  // D next to C
            booked[idx] = true;
            cost[idx] = c;
            total += c;
            count++;
        }
    }

    public int getTotalTime() {
        return (int) total;
    }

    public int getMinTime() {
        return count;
    }
}
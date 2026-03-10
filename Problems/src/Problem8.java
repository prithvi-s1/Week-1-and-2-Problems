public class Problem8 {
    private String[] spots = new String[500];

    public int parkVehicle(String licensePlate) {
        int hash = Math.abs(licensePlate.hashCode() % 500);
        int i = 0;
        while (i < 500) {
            int spot = (hash + i) % 500;
            if (spots[spot] == null) {
                spots[spot] = licensePlate;
                return spot;
            }
            i++;
        }
        return -1;
    }

    public void exitVehicle(int spot) {
        spots[spot] = null;
    }
}
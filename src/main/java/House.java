public class House extends Building {
    public int numOfRoom;
    private boolean hasGarage;

    public House(String owner, String address, int numOfRoom, boolean hasGarage) {
        super(owner, address);
        this.numOfRoom = numOfRoom;
        this.hasGarage = hasGarage;
    }

    public int getNumOfRoom() {
        return numOfRoom;
    }

    public boolean isHasGarage() {
        return hasGarage;
    }
    public void setNumOfRoom(int numOfRoom) {
        this.numOfRoom = numOfRoom;
    }
    public void setHasGarage(boolean hasGarage) {
        this.hasGarage = hasGarage;
    }

    @Override
    public String toString() {
        return "House{" +
                "numOfRoom=" + numOfRoom +
                ", hasGarage=" + hasGarage +
                '}';
    }
}

class Building {
    private String owner;
    private String address;

    public Building(String owner, String address) {
        this.owner = owner;
        this.address = address;
    }

    public String getOwner() {
        return owner;
    }

    public String getAddress() {
        return address;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "mybuilding{" +
                "owner='" + owner + '\'' +
                ", address='" + address + '\'' +
                '}';
    }

    static void main() {
        Building b1=new Building("Peter","123 Main St");
        System.out.println(b1);
    }


}



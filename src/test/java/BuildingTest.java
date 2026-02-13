import static org.junit.jupiter.api.Assertions.*;

class BuildingTest {

    @org.junit.jupiter.api.Test
    void setOwner() {
        Building b1=new Building("Peter","111 high");
        b1.setOwner("talal");
        assertEquals("talal",b1.getOwner());
    }

    @org.junit.jupiter.api.Test
    void setAddress() {
        Building b1=new Building("peter","111 high");
        b1.setOwner("talal");
        assertEquals("talal",b1.getOwner());

    }

    @org.junit.jupiter.api.Test
    void createTest() {

    }
}
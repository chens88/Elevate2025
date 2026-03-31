package Hotel_Project;


public class Room{
    private int roomNum;
    private boolean clean;
    private boolean available;
    private RoomType roomType;

    public Room(RoomType roomType, int roomNum, boolean clean, boolean available){
        this.roomType = roomType;
        this.roomNum = roomNum;
        this.clean = clean;
        this.available = available;
    }

    public String getRoomType(){
        return roomType.getType();
    }
    public int getRoomNum() {
        return roomNum;
    }

    public boolean isClean() {
        return clean;
    }

    public boolean isAvailable() {
        return available;
    }


    public void setClean(boolean clean) {
        this.clean = clean;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return roomType.toString() +
                " roomNum=" + roomNum +
                ", clean=" + clean +
                ", available=" + available;
    }
}

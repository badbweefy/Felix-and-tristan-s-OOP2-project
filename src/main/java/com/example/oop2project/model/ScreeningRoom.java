package com.example.oop2project.model;

/**
 * Represents a screening room in the cinema.
 * Each screening room has a unique ID, a name, and a maximum capacity.
 *
 * @author Felix Leblanc Roy
 */
public class ScreeningRoom {
    private int aRoomID;
    private String aRoomName;
    private int aRoomCapacity;

    /**
     * Constructs a ScreeningRoom with the specified ID, capacity, and name.
     *
     * @param pRoomID the unique ID of the screening room
     * @param pCapacity the maximum number of people the room can accommodate
     * @param pRoomName the name of the screening room
     */
    public ScreeningRoom(int pRoomID, int pCapacity, String pRoomName) {
        setRoomID(pRoomID);
        setCapacity(pCapacity);
        setRoomName(pRoomName);
    }

    /**
     * Gets the ID of the screening room.
     *
     * @return the screening room's ID
     */
    public int getRoomID() {
        return aRoomID;
    }

    /**
     * Sets the ID of the screening room.
     *
     * @param pRoomID the new ID of the screening room
     */
    public void setRoomID(int pRoomID) {
        this.aRoomID = pRoomID;
    }

    /**
     * Gets the name of the screening room.
     *
     * @return the screening room's name
     */
    public String getRoomName() {
        return aRoomName;
    }

    /**
     * Sets the name of the screening room.
     *
     * @param pRoomName the new name of the screening room
     */
    public void setRoomName(String pRoomName) {
        this.aRoomName = pRoomName;
    }

    /**
     * Gets the maximum capacity of the screening room.
     *
     * @return the room's maximum capacity
     */
    public int getCapacity() {
        return aRoomCapacity;
    }

    /**
     * Sets the maximum capacity of the screening room.
     *
     * @param pCapacity the new maximum capacity of the room
     */
    public void setCapacity(int pCapacity) {
        this.aRoomCapacity = pCapacity;
    }
}

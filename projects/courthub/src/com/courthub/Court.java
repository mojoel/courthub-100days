package com.courthub;

public class Court {
    private static int nextId = 1;
    private int id;
    private String name;
    private CourtType type;
    private int openHour;
    private int closeHour;
    public Court(String name, CourtType type, int openHour, int closeHour)
        {
        this.id = nextId++;
        this.name = name;
        this.type = type;
        this.openHour = openHour;
        this.closeHour = closeHour;
        }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CourtType getType() {
        return type;
    }

    public void setType(CourtType type) {
        this.type = type;
    }

    public int getOpenHour() {
        return openHour;
    }

    public void setOpenHour(int openHour) {
        this.openHour = openHour;
    }

    public int getCloseHour() {
        return closeHour;
    }

    public void setCloseHour(int closeHour) {
        this.closeHour = closeHour;
    }

    @Override
    public String toString() {
        return "Court{id=" + id + "," +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", openHour=" + openHour +
                ", closeHour=" + closeHour +
                '}';
    }

    public Court(String name, CourtType type){
        this(name , type ,8 , 22 );

    }
}

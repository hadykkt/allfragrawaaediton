package com.example.all_fragment;

public class SmellsItem {
    private String name;
    private String age;
    private String soloar;
    private String distance;
    private String photo;

    public SmellsItem() { }

    public SmellsItem(String name, String mood, String year, String type, String photo) {
        this.name = name;
        this.age= mood;
        this.soloar = year;
        this.distance= type;
        this.photo = photo;
    }

    public String getName() { return name; }
    public String getMood() { return age; }
    public String getYear() { return soloar; }
    public String getType() { return distance; }
    public String getPhoto() { return photo; }


}

package com.example.tripplanningapp;

import java.io.Serializable;

public class TripItem implements Serializable {

    private long id;
    private String title;
    private String destination;
    private String date;          // we’ll store it as "dd/MM/yyyy"
    private String tripType;      // Leisure / Work / Family
    private boolean requiresVisa; // Switch
    private boolean important;    // CheckBox
    private String notes;

    public TripItem(long id, String title, String destination, String date,
                    String tripType, boolean requiresVisa, boolean important, String notes) {
        this.id = id;
        this.title = title;
        this.destination = destination;
        this.date = date;
        this.tripType = tripType;
        this.requiresVisa = requiresVisa;
        this.important = important;
        this.notes = notes;
    }

    public TripItem() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTripType() { return tripType; }
    public void setTripType(String tripType) { this.tripType = tripType; }

    public boolean isRequiresVisa() { return requiresVisa; }
    public void setRequiresVisa(boolean requiresVisa) { this.requiresVisa = requiresVisa; }

    public boolean isImportant() { return important; }
    public void setImportant(boolean important) { this.important = important; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}

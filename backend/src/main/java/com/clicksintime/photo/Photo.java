package com.clicksintime.photo;

import java.time.LocalDate;
import java.util.UUID;

public class Photo {
    private final UUID id;      // Required, no change
    private String name;        // Required, changeable
    private String filePath;    // Required, changeable
    private long size;           // Optional, changeable
    private boolean favourite;  // Optional, changeable
    private String location;    // Optional, changeable
    private String album;       // Optional, changeable
    private LocalDate date;     // Optional, changeable

    public Photo(String name, String filePath) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.filePath = filePath;
    }

    public String toString() {
        return id + " " + name + " " + filePath + " " + size + " " + favourite + " " + location + " " + album + " " + date + "";
    }

    public UUID getId() {
        return this.id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isFavourite() {
        return favourite;
    }

    public String getName() {
        return name;
    }

    public long getSize() {
        return size;
    }
}

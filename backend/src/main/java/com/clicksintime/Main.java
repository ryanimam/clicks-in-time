package com.clicksintime;

import com.clicksintime.photo.Photo;
import com.clicksintime.photo.PhotoLibrary;

public class Main {
    public static void main(String[] args) {
        Photo photo = new Photo("My favourite", "C:/Users/");
        Photo photo1 = new Photo("My favourite 2", "C:/Users/Ryo");

        PhotoLibrary lib = new PhotoLibrary();
        lib.addPhoto(photo);
        lib.addPhoto(photo1);
    }
}

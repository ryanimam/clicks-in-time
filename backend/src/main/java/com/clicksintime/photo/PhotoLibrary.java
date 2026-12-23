package com.clicksintime.photo;

import java.util.*;

public class PhotoLibrary {
    private final Map<UUID, Photo> photoLibrary;

    public PhotoLibrary() {
        this.photoLibrary = new HashMap<>();
    }

    public String toString() {
        System.out.println(photoLibrary);
        return "";
    }

    public void addPhoto(Photo photo) {
        if (photo == null) {
            throw new IllegalArgumentException("Invalid photo!");
        }

        UUID photoId = photo.getId();
        if (photoId == null) {
            throw new RuntimeException();
        }

        if (photoLibrary.containsKey(photoId)) {
            throw new IllegalArgumentException("Photo exists in library!");
        }

        this.photoLibrary.put(photoId, photo);
    }

    public Photo getPhoto(UUID photoId) {
        if (photoId == null) {
            throw new IllegalArgumentException("Invalid photo id!");
        }

        return photoLibrary.get(photoId);
    }

    public boolean deletePhoto(UUID photoId) {
        if (photoId == null) {
            throw new IllegalArgumentException("Invalid photo id!");
        }

        return this.photoLibrary.remove(photoId) != null;
    }

    public boolean renamePhoto(UUID photoId, String name) {
        Photo targetPhoto = getPhoto(photoId);

        if (targetPhoto == null) {
            return false;
        }

        targetPhoto.setName(name);
        return true;
    }

    public List<Photo> getAllPhotos() {
        return new ArrayList<>(photoLibrary.values());
    }

    public List<Photo> getFavouritePhotos() {
        return photoLibrary.values()
                .stream()
                .filter(Photo::isFavourite)
                .toList();
    }

    public List<Photo> searchPhotos(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            throw new IllegalArgumentException("Invalid keyword!");
        }

        String keywordProcessed = keyword.strip().toLowerCase(Locale.ROOT);

        return photoLibrary.values()
                .stream()
                .filter(e ->
                    e.getName()
                    .toLowerCase(Locale.ROOT)
                    .contains(keywordProcessed))
                .toList();
    }

    public List<Photo> getPhotosSortedByName() {
        return photoLibrary.values()
                .stream()
                .sorted(Comparator.comparing(Photo::getName, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public List<Photo> getPhotosSortedBySize() {
        return photoLibrary.values()
                .stream()
                .sorted(
                        Comparator.comparingLong(Photo::getSize) // sort by size
                                .reversed()                      // descending
                                .thenComparing(Photo::getName, String.CASE_INSENSITIVE_ORDER)
                )
                .toList();
    }

    public List<Photo> getPhotosSortedByFavourite() {
        return photoLibrary.values()
                .stream()
                .sorted(
                        Comparator.comparing(Photo::isFavourite) // sort by favourites
                                .reversed()                      // true first
                                .thenComparing(Photo::getSize)   // sort by size
                                .thenComparing(Photo::getName,  String.CASE_INSENSITIVE_ORDER)
                )
                .toList();
    }
}

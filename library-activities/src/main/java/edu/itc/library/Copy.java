package edu.itc.library;

public record Copy(String barcode, String title, boolean available) {
    public boolean isAvailable() {
        return available;
    }
}

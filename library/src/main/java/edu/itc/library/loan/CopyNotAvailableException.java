package edu.itc.library.loan;

public class CopyNotAvailableException extends RuntimeException {
    private final String barcode;

    public CopyNotAvailableException(String barcode) {
        super("Copy " + barcode + " is not available");
        this.barcode = barcode;
    }

    public String barcode() { return barcode; }
}

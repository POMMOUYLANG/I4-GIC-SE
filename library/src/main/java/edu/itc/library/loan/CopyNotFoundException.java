package edu.itc.library.loan;

public class CopyNotFoundException extends RuntimeException {
    private final String barcode;

    public CopyNotFoundException(String barcode) {
        super("Copy " + barcode + " not found");
        this.barcode = barcode;
    }

    public String barcode() { return barcode; }
}

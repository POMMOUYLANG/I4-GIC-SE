package edu.itc.library.domain;

import jakarta.persistence.*;

@Entity
public class Copy {
    @Id
    private String barcode;
    private String shelf;

    @Enumerated(EnumType.STRING)
    private CopyStatus status = CopyStatus.AVAILABLE;

    protected Copy() {}

    Copy(String barcode, String shelf) {
        this.barcode = barcode;
        this.shelf = shelf;
    }

    public void markOnLoan() {
        if (status != CopyStatus.AVAILABLE && status != CopyStatus.RESERVED) {
            throw new IllegalStateException("copy " + barcode + " is " + status);
        }
        status = CopyStatus.ON_LOAN;
    }

    public void markAvailable() {
        status = CopyStatus.AVAILABLE;
    }

    public void markLost() {
        status = CopyStatus.LOST;
    }

    public CopyStatus status() { return status; }
    public String barcode() { return barcode; }
    public String shelf() { return shelf; }
}

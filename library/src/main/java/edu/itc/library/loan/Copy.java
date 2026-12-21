package edu.itc.library.loan;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Copy {
    @Id @GeneratedValue private Long id;
    private String barcode;
    @Enumerated(EnumType.STRING) private CopyStatus status = CopyStatus.AVAILABLE;

    protected Copy() { }

    public Copy(String barcode, CopyStatus status) {
        this.barcode = barcode;
        this.status = status;
    }

    public boolean isAvailable() { return status == CopyStatus.AVAILABLE; }
    public void markBorrowed() { this.status = CopyStatus.BORROWED; }
    public void markAvailable() { this.status = CopyStatus.AVAILABLE; }
    public String getBarcode() { return barcode; }
    public CopyStatus getStatus() { return status; }
}

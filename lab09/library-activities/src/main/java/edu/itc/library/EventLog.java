package edu.itc.library;

public interface EventLog {
    void fulfilled(Reservation reservation, Copy copy);
}

package edu.itc.library.imports;

public interface BookRepository {
    void beginBatch();
    void save(Book book);
    void commitBatch();
    void rollbackBatch();
}

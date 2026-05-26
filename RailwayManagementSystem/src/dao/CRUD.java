package dao;

// Generic interface for CRUD operations
public interface CRUD<T> {

    // Add new record
    void add(T t) throws Exception;

    // View all records
    void viewAll() throws Exception;

    // View record by ID
    void viewById(int id) throws Exception;

    // Update record using ID
    void update(int id, T t) throws Exception;

    // Delete record using ID
    void delete(int id) throws Exception;
}

package repository;

import java.util.List;


public interface CrudRepository<T> {
    void create(T entity);
    T findById(int id);
    List<T> findAll();
    boolean delete(int id);
}
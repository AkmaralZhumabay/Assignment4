package repository.interfaces;

import java.util.List;

public interface CrudRepository<T> {
    int create(T entity);
    List<T> getAll();
    T getById(int id);
    int update(int id, T entity);
    int delete(int id);
}
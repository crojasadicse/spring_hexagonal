package com.todo.hexagonal.commos;



public interface ICrudCommons<T, ID> {

    T save(T entity);

    T read(ID id);

    T update(T entity);

    void delete(ID id);

}

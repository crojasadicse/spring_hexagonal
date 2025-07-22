package com.todo.hexagonal.commons;



public interface ICrudCommons<T, ID> {

    T save(T entity);

    T read(ID id);

    T update(ID id,T entity);

    void delete(ID id);

}

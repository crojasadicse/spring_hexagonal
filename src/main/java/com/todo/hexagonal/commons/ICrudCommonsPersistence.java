package com.todo.hexagonal.commons;

import java.util.Optional;

public interface ICrudCommonsPersistence<T, ID> {

    T save(T entity);

    Optional<T> read(ID id);

    void delete(ID id);

}

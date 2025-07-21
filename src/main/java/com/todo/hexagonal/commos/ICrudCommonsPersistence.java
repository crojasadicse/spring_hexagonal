package com.todo.hexagonal.commos;

import java.util.Optional;

public interface ICrudCommonsPersistence<T, ID> {

    T save(T entity);

    Optional<T> read(ID id);

    void delete(ID id);

}

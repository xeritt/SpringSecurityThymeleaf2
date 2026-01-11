package ru.javacourse.dbclient.repositories;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.javacourse.dbclient.dto.Test;

@Repository
public interface TestRepository extends CrudRepository<Test, Long> {

    @Query("SELECT version()")
    String getVersion();
}
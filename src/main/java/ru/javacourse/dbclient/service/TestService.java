package ru.javacourse.dbclient.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ru.javacourse.dbclient.repositories.TestRepository;

@Service
@AllArgsConstructor
public class TestService {

    private TestRepository repository;

    public String getVersion() {
        return repository.getVersion();
    }
}

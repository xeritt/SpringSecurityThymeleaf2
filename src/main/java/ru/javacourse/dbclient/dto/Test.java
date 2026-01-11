package ru.javacourse.dbclient.dto;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import jakarta.persistence.Id;
import java.io.Serializable;

@AllArgsConstructor
@Entity
public class Test implements Serializable {

    @Id
    Long id;
    String name;
}

package ru.javacourse.dbclient.controller;
import lombok.AllArgsConstructor;

import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.javacourse.dbclient.service.TestService;


@RestController
@RequestMapping("/request")
@AllArgsConstructor
@Log4j2
public class MainController {

    private TestService testService;

    @GetMapping("/version")
    public String version(){
        return testService.getVersion();
    }

}

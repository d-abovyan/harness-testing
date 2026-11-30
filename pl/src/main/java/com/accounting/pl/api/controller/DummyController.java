package com.accounting.pl.api.controller;

import com.accounting.pl.api.service.DummyService;
import com.accounting.pl.entity.Dummy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dummy")
public class DummyController {

    private final DummyService dummyService;

    @Autowired
    public DummyController(DummyService dummyService) {
        this.dummyService = dummyService;
    }

    @PostMapping
    public Dummy save(@RequestBody Dummy dummy) {
        return dummyService.save(dummy);
    }
}

package com.accounting.pl.api.service;

import com.accounting.pl.api.repository.DummyRepository;
import com.accounting.pl.entity.Dummy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DummyService {

    private final DummyRepository dummyRepository;

    @Autowired
    public DummyService(DummyRepository dummyRepository) {
        this.dummyRepository = dummyRepository;
    }

    public Dummy save(Dummy dummy) {
        return dummyRepository.save(dummy);
    }
}

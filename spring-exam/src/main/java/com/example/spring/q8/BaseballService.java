package com.example.spring.q8;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class BaseballService {

    private BaseballRepository repository;

    public BaseballService(BaseballRepository repository) {
        this.repository = repository;
    }

    public BaseballDomain load(Integer id) {
        return repository.load(id);
    }

    public List<BaseballDomain> findAll() {
        return repository.findAll();
    }

    public BaseballDomain save(BaseballDomain baseballDomain) {
        return repository.save(baseballDomain);
    }

    public void delete(Integer id) {
        repository.delete(id);
    }

}

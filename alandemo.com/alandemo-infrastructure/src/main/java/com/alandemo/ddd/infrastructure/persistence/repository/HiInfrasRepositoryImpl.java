package com.alandemo.ddd.infrastructure.persistence.repository;

import com.alandemo.ddd.repository.HiDomainRepository;
import org.springframework.stereotype.Service;

@Service
public class HiInfrasRepositoryImpl   implements HiDomainRepository {

    @Override
    public String sayHi(String who) {
        return "Hi Infrastructure";
    }
}

package com.eni.demonosql.dal;

import com.eni.demonosql.bo.Stagiaire;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StagiaireRepository extends MongoRepository<Stagiaire, String> {
}

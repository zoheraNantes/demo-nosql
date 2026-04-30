package com.eni.demonosql.dal;

import com.eni.demonosql.bo.Formateur;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FormateurRepository extends MongoRepository<Formateur, String> {
}

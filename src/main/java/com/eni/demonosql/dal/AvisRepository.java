package com.eni.demonosql.dal;


import com.eni.demonosql.bo.Avis;
import com.eni.demonosql.bo.clefcomposite.Cours;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(collectionResourceRel = "avis", path = "avis")

public interface AvisRepository extends MongoRepository<Avis, String> {

    List<Avis> findByNoteCours(int note);

    List<Avis> findByNoteCoursGreaterThan(int note);

    List<Avis> findByNoteCoursLessThan(int note);

    List<Avis> findByStagiaireImmatriculation(String immatriculation);

    List<Avis> findByFormateurEmail(String email);

    List<Avis> findByCours(Cours cours);

}

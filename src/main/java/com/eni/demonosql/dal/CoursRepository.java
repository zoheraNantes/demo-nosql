package com.eni.demonosql.dal;

import com.eni.demonosql.bo.clefcomposite.Cours;
import com.eni.demonosql.bo.clefcomposite.CoursId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(collectionResourceRel = "cours", path = "cours")
public interface CoursRepository extends MongoRepository<Cours, CoursId> {
}

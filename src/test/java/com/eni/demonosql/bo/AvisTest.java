package com.eni.demonosql.bo;

import com.eni.demonosql.dal.AvisRepository;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@Slf4j
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)


@SpringBootTest
public class AvisTest {


    @Autowired
    private AvisRepository avisRepository;

    @Test
    @Order(1)
    void test_save() {
        Avis avis = Avis.builder()
                .notePedagogique(5)
                .commentairePedagogique("commentaire pedagogique")
                .noteCours(4)
                .commentaireCours("commentaire cours")
                .build();


        Avis avidDB = avisRepository.save(avis);

        log.info(avidDB.toString());

        Assertions.assertThat(avidDB.getId()).isNotBlank();

    }

    @Test
    @Order(2)
    void test_saveSansCommentaire() {
        Avis avis = Avis.builder()
                .notePedagogique(5)
                .commentairePedagogique("")
                .noteCours(4)
                .commentaireCours("")
                .build();


        Avis avidDB = avisRepository.save(avis);

        log.info(avidDB.toString());

        Assertions.assertThat(avidDB.getId()).isNotBlank();
    }

    @Test
    void test_findAll() {
        List<Avis> avis = avisRepository.findAll();

        log.info(avis.toString());

        Assertions.assertThat(avis.size()).isGreaterThan(2);
    }

}
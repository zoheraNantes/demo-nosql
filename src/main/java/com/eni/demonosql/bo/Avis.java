package com.eni.demonosql.bo;


import com.eni.demonosql.bo.clefcomposite.Cours;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Builder


@Document(collection = "review")
public class Avis {

    @Id
    private String id;

    @Field(name = "pedagogical_note")
    private int notePedagogique;


    @Field(name = "pedagogical_commentary")
    private String commentairePedagogique;


    @Field(name = "course_note")
    private int noteCours;


    @Field(name = "course_commentary")
    private String commentaireCours;


    //association embarqué
    @Field(name = "student")
    private Stagiaire stagiaire;

    @DocumentReference
    @Field(name = "trainer_id")
    private Formateur formateur;

    @DBRef
    @Field(name = "computer_course_id")
    private Cours cours;


}

package com.eni.demonosql.bo;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Builder


@Document(collection = "Trainer")
public class Formateur {

    @Id
    private String email;




    @Field(name = "last_name")
    @Indexed(unique = true)
    private String nom;

    @Field(name = "first_name")
    @Indexed(unique = true)
    private String prenom;

    //private String id;



}

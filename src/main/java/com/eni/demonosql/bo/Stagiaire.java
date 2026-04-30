package com.eni.demonosql.bo;


import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Builder


@Document(collection = "student")
public class Stagiaire {

    @Field(name = "student_registration")
    private String immatriculation;

    @Field(name = "classe_id")
    private String promotion;

}

package com.eni.demonosql.bo.clefcomposite;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Builder


@Document(collection = "course")
public class Cours {


    @Id
    private CoursId id;

    private String titre;

    private int duree;

}

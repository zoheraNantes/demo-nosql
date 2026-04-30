package com.eni.demonosql.bo.clefcomposite;


import lombok.*;
import org.springframework.data.mongodb.core.mapping.Field;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Builder

public class CoursId implements Serializable {

    private String reference;


    @Field(name = "computer_science_course")
    private String filiere;

    }


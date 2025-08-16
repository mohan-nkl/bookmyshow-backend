package org.projects.bookmyshow.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Location extends BaseModel {

    @OneToMany(mappedBy = "location")
    private List<Theatre> theatres;

    private String name;
}

/*
The Lombok provides a library of annotations.
The Getter library provides getters for all attributes in the class.
The Setter library provides setters for all attributes in the class.
This helps us in reducing the amount of code that we write.
But there is a constraint.
If we want to do some validations in the setters, then this won't help.
We have to manually create a setter for this purpose.
 */

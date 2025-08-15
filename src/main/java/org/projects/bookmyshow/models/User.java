package org.projects.bookmyshow.models;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class User extends BaseModel {
    private int age;
    private String email;
    private String password;
    private String mobileNumber;
    // private List<Ticket> tickets;
}

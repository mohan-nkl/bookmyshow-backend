package org.projects.bookmyshow.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity(name = "seats")
public class Seat extends BaseModel {

    private String seatNumber;

    @Column(name = "rowz")
    private int row;

    @Column(name = "columnz")
    private int column;

    @ManyToOne
    private SeatType seatType;
}

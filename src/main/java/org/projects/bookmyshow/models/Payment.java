package org.projects.bookmyshow.models;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Payment extends BaseModel {
    private int amount;
    private PaymentProvider paymentProvider;
    private LocalDateTime time;
    private String reference_id;
    private PaymentStatus paymentStatus;
    private PaymentType paymentType;
}

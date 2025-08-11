package com.seatOnWheels.seat_on_wheels.entity;


import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class SeatPosition {

    @NotBlank(message = "Row label must not be blank")
    private String rowLabel;

    @Positive(message = "Column number must be positive")
    private int columnNumber;

    private boolean isAvailable = true;
    /**
     * Returns a readable seat code (e.g., A1, B3).
     */
    public String getSeatCode() {
        return rowLabel.toUpperCase() + columnNumber;
    }
}


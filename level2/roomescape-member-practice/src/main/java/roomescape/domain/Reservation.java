package roomescape.domain;

import java.time.LocalDate;
import roomescape.exception.IllegalNameException;

public record Reservation(
        Long id,
        String name,
        LocalDate localDate,
        ReservationTime reservationTime,
        Theme theme
) {
    public Reservation {
        validateMemberName(name);
    }

    public Reservation(
            String name,
            LocalDate localDate,
            ReservationTime reservationTime,
            Theme theme
    ) {
        this(null, name, localDate, reservationTime, theme);
    }

    private void validateMemberName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("이름이 비었습니다.");
        }
        if (name.length() < 2 || name.length() > 10) {
            throw new IllegalNameException("이름 규정은 2글자 이상 10글자 이하입니다.");
        }
    }
}

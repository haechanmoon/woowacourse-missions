package roomescape.domain;

import java.time.LocalTime;

public record ReservationTime(
        Long id,
        LocalTime startAt
) {
    public ReservationTime(LocalTime localTime) {
        this(null, localTime);
    }
}

package roomescape.domain;

import java.time.LocalTime;

public record ReservationTime(
        Long id,
        LocalTime localTime
) {
    public ReservationTime(LocalTime localTime) {
        this(null, localTime);
    }
}

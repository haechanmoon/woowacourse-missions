package roomescape.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import roomescape.exception.IllegalNameException;

class ReservationTest {

    @ParameterizedTest
    @ValueSource(strings = {"한", "동", "휘", "이름은열글자이상이될수없습니다"})
    @DisplayName("예약자 이름은 2글자에서 10글자 이내이다.")
    void validate_member_name(String name) {
        //given
        ReservationTime reservationTime = new ReservationTime(LocalTime.now());
        Theme theme = new Theme("공포", "무서움", "horror.png");

        //when && then
        assertThatThrownBy(() -> new Reservation(name, LocalDate.now(), reservationTime, theme))
                .isInstanceOf(IllegalNameException.class)
                .hasMessageContaining("2글자 이상 10글자 이하");
    }
}

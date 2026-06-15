package roomescape.dao;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalTime;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.jdbc.core.JdbcTemplate;
import roomescape.domain.ReservationTime;
import roomescape.exception.ResourceNotFoundException;

@JdbcTest
class ReservationTimeDaoTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    @DisplayName("모든 예약 시간들을 잘 저장되는지 확인한다.")
    void test_save_time() {
        //given
        ReservationTimeDao reservationTimeDao = new ReservationTimeDao(jdbcTemplate);
        ReservationTime reservationTimeTen = new ReservationTime(LocalTime.of(10, 0));
        ReservationTime reservationTimeEleven = new ReservationTime(LocalTime.of(11, 0));

        //when
        reservationTimeDao.save(reservationTimeTen);
        reservationTimeDao.save(reservationTimeEleven);

        //then
        assertThat(reservationTimeDao.findAll()).hasSize(2);
    }

    @Test
    @DisplayName("예약 시간들을 잘 저장하고 id로 가져오는 것을 테스트한다.")
    void test_get_time_by_id() {
        //given
        ReservationTimeDao reservationTimeDao = new ReservationTimeDao(jdbcTemplate);
        ReservationTime reservationTimeTen = new ReservationTime(LocalTime.of(10, 0));
        ReservationTime savedReservationTime = reservationTimeDao.save(reservationTimeTen);
        Long id = savedReservationTime.id();

        //when
        ReservationTime reservationTime = reservationTimeDao.findById(id);

        //then
        assertThat(reservationTime.startAt()).isEqualTo(LocalTime.of(10, 0));
    }

    @Test
    @DisplayName("존재하지 않는 예약 시간을 가져올 때를 테스트한다.")
    void test_empty_time_getById() {
        //given
        ReservationTimeDao reservationTimeDao = new ReservationTimeDao(jdbcTemplate);
        ReservationTime reservationTimeTen = new ReservationTime(LocalTime.of(10, 0));
        reservationTimeDao.save(reservationTimeTen);

        //when && then
        assertThatThrownBy(() -> reservationTimeDao.findById(2L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("존재하지 않는 시간");
    }

    @Test
    @DisplayName("시간을 삭제했는지 확인하는 테스트입니다.")
    void delete_test() {
        //given
        ReservationTimeDao reservationTimeDao = new ReservationTimeDao(jdbcTemplate);
        ReservationTime reservationTimeTen = new ReservationTime(LocalTime.of(10, 0));
        reservationTimeDao.save(reservationTimeTen);

        //when
        reservationTimeDao.deleteById(1L);

        //then
        assertThat(reservationTimeDao.findAll()).hasSize(0);
    }

    @Test
    @DisplayName("시간 변경이 잘 이루어지는 지 테스트입니다.")
    void update_test() {
        //given
        ReservationTimeDao reservationTimeDao = new ReservationTimeDao(jdbcTemplate);
        ReservationTime reservationTimeTen = new ReservationTime(LocalTime.of(10, 0));
        reservationTimeDao.save(reservationTimeTen);

        ReservationTime reservationTime = new ReservationTime(LocalTime.of(11, 0));

        //when
        reservationTimeDao.update(reservationTime);

        //then
        assertThat(reservationTime.startAt()).isEqualTo(LocalTime.of(11, 0));
    }
}

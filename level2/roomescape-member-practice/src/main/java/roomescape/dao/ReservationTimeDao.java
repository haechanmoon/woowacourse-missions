package roomescape.dao;

import java.sql.PreparedStatement;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import roomescape.domain.ReservationTime;
import roomescape.exception.ResourceNotFoundException;

@Repository
public class ReservationTimeDao {

    private final JdbcTemplate jdbcTemplate;


    public ReservationTimeDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public ReservationTime save(ReservationTime reservationTime) {
        String sql = "INSERT INTO reservation_time (start_at) VALUES (?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement preparedStatement = connection.prepareStatement(sql, new String[]{"id"});
            preparedStatement.setString(1, reservationTime.startAt().toString());
            return preparedStatement;
        }, keyHolder);
        long newId = Objects.requireNonNull(keyHolder.getKey()).longValue();
        return new ReservationTime(newId, reservationTime.startAt());
    }

    public List<ReservationTime> findAll() {
        String sql = "SELECT id, start_at FROM reservation_time ORDER BY start_at ASC";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            long id = rs.getLong("id");
            LocalTime startAt = LocalTime.parse(rs.getString("start_at"));

            return new ReservationTime(id, startAt);
        });
    }

    public ReservationTime findById(Long id) {
        String sql = "SELECT id, start_at FROM reservation_time WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> new ReservationTime(
                    rs.getLong("id"),
                    LocalTime.parse(rs.getString("start_at"))
            ), id);
        } catch (EmptyResultDataAccessException e) {
            throw new ResourceNotFoundException("존재하지 않는 시간입니다.");
        }
    }

    public void deleteById(Long id) {
        String sql = "DELETE FROM reservation_time WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    public void update(ReservationTime editedTime) {
        String sql = "UPDATE reservation_time SET start_at = ?";
        jdbcTemplate.update(sql, editedTime.startAt());
    }
}

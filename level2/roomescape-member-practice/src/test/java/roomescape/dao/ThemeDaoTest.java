package roomescape.dao;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.jdbc.core.JdbcTemplate;
import roomescape.domain.Theme;
import roomescape.exception.ResourceNotFoundException;

@JdbcTest
class ThemeDaoTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    @DisplayName("2개의 테마가 저장되고 조회되는지 테스트합니다")
    void theme_save_findAll() {
        //given
        ThemeDao themeDao = new ThemeDao(jdbcTemplate);
        Theme themeHorror = new Theme("공포", "무서움", "horror.png");
        Theme themeHappy = new Theme("행복", "재밌음", "happy.png");

        //when
        themeDao.save(themeHorror);
        themeDao.save(themeHappy);
        List<Theme> themes = themeDao.findAll();

        //then
        assertThat(themes).hasSize(2);
    }

    @Test
    @DisplayName("아이디를 통한 Theme 을 조회하는 테스트입니다.")
    void theme_findById() {
        //given
        ThemeDao themeDao = new ThemeDao(jdbcTemplate);
        Theme theme = new Theme("공포", "무서움", "horror.png");

        //when
        themeDao.save(theme);
        Theme foundedTheme = themeDao.findById(1L);

        //then
        assertThat(foundedTheme.name()).isEqualTo("공포");
    }

    @Test
    @DisplayName("존재하지 않는 예약을 조회 테스트입니다.")
    void find_empty_theme_by_id() {
        //given
        ThemeDao themeDao = new ThemeDao(jdbcTemplate);
        Theme theme = new Theme("공포", "무서움", "horror.png");

        //when
        themeDao.save(theme);

        //then
        assertThatThrownBy(() -> themeDao.findById(2L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("존재하지 않는 테마");
    }
}

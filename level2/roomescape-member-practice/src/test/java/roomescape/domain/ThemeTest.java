package roomescape.domain;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import roomescape.exception.IllegalNameException;

class ThemeTest {

    @ParameterizedTest
    @ValueSource(strings = {"공", "포", "테마이름이10글자이상일때를테스트"})
    @DisplayName("테마 이름이 2글자 이상 10글자 이하 실패 테스트입니다.")
    void theme_name_duplicated(String name) {
        //given & when & then
        assertThatThrownBy(() -> new Theme(name, "무섭습니다. 주의하세요", "www.roomescape.com/horror"))
                .isInstanceOf(IllegalNameException.class)
                .hasMessageContaining("이름 규정");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    @DisplayName("테마 이름이 빈 값일 때 실패 테스트입니다.")
    void theme_name_empty(String name) {
        //given & when & then
        assertThatThrownBy(() -> new Theme(name, "무섭습니다. 주의하세요", "www.roomescape.com/horror"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이름이 비었");
    }
}                                                                                                                                                                                                                                                                                           

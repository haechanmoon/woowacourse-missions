package roomescape.domain;

import roomescape.exception.IllegalNameException;

public record Theme(
        Long id,
        String name,
        String description,
        String thumbnail
) {
    public Theme {
        validateThemeName(name);
    }

    public Theme(String name, String description, String thumbnail) {
        this(null, name, description, thumbnail);
    }

    private void validateThemeName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("이름이 비었습니다.");
        }
        if (name.length() < 2 || name.length() > 10) {
            throw new IllegalNameException("이름 규정은 2글자 이상 10글자 이하입니다.");
        }
    }
}

package roomescape.domain;

import roomescape.exception.IllegalNameException;

public class Theme {

    private final String name;
    private final String description;
    private final String url;

    public Theme(String name, String description, String url) {
        validateThemeName(name);
        this.name = name;
        this.description = description;
        this.url = url;
    }

    private void validateThemeName(String name) {
        if (name.isBlank()) {
            throw new NullPointerException("이름이 비었습니다.");
        }
        if (name.length() < 2 || name.length() > 10) {
            throw new IllegalNameException("이름 규정은 2글자 이상 10글자 이하입니다.");
        }
    }
}

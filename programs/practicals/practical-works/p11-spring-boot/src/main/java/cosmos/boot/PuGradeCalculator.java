package cosmos.boot;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// @Component: Spring creates ONE object of this class (a "bean") and injects it where needed
@Component
public class PuGradeCalculator implements GradeCalculator {
    private final int passMark;

    // @Value injects a setting from application.properties
    public PuGradeCalculator(@Value("${app.pass-mark}") int passMark) {
        this.passMark = passMark;
    }

    @Override
    public String grade(int marks) {
        if (marks < passMark) return "F";
        if (marks >= 90) return "A";
        if (marks >= 80) return "A-";
        if (marks >= 70) return "B+";
        if (marks >= 60) return "B";
        return "C";
    }
}

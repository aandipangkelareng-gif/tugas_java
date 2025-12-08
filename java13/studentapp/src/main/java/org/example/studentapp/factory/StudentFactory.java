package org.example.studentapp.factory;

import org.example.studentapp.model.ExchangeStudent;
import org.example.studentapp.model.RegularStudent;
import org.example.studentapp.model.ScholarshipStudent;
import org.example.studentapp.model.Student;

public class StudentFactory {

    public enum Type { REGULAR, EXCHANGE, SCHOLARSHIP }

    public static Student create(Type type, String npm, String name, double gpa, String extra) {

        return switch (type) {
            case REGULAR -> new RegularStudent(npm, name, gpa);

            case EXCHANGE -> new ExchangeStudent(
                    npm, name, gpa, extra
            );

            case SCHOLARSHIP -> new ScholarshipStudent(
                    npm, name, gpa, Double.parseDouble(extra)
            );
        };
    }
}
